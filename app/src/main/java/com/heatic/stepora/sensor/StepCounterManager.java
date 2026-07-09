package com.heatic.stepora.sensor;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

public class StepCounterManager implements SensorEventListener {

    private static final String PREF = "stepora_pref";
    private static final String BASE_STEPS = "base_steps";

    private final SensorManager sensorManager;
    private final Sensor stepSensor;
    private final SharedPreferences preferences;

    private final StepCounterListener listener;

    public StepCounterManager(Context context,
                              StepCounterListener listener) {

        this.listener = listener;

        sensorManager =
                (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);

        stepSensor =
                sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);

        preferences =
                context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public void start() {

        if (stepSensor != null) {
            sensorManager.registerListener(
                    this,
                    stepSensor,
                    SensorManager.SENSOR_DELAY_UI
            );
        }
    }

    public void stop() {
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {

        int totalSteps = (int) event.values[0];

        int baseSteps = preferences.getInt(BASE_STEPS, -1);

        if (baseSteps == -1) {
            preferences.edit().putInt(BASE_STEPS, totalSteps).apply();
            baseSteps = totalSteps;
        }

        int todaySteps = totalSteps - baseSteps;

        listener.onStepChanged(todaySteps);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}