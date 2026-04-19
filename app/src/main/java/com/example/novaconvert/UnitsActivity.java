package com.example.novaconvert;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import com.example.novaconvert.adapters.QuantitiesAdapter;
import com.example.novaconvert.adapters.UnitsAdapter;
import com.example.novaconvert.dataProviders.UnitAreaDataProvider;
import com.example.novaconvert.dataProviders.UnitDigitalDataProvider;
import com.example.novaconvert.dataProviders.UnitLengthDataProvider;
import com.example.novaconvert.dataProviders.UnitTemperatureDataProvider;
import com.example.novaconvert.dataProviders.UnitTimeDataProvider;
import com.example.novaconvert.dataProviders.UnitVolumeDataProvider;
import com.example.novaconvert.dataProviders.UnitWeightDataProvider;
import com.example.novaconvert.models.DataItemQuantities;
import com.example.novaconvert.models.DataItemUnits;

import java.util.List;
import java.util.Objects;

public class UnitsActivity extends AppCompatActivity {

    public DataItemQuantities itemQuantities;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_units);
        Toolbar toolbar = findViewById(R.id.toolbar_units);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        itemQuantities = Objects.requireNonNull(getIntent().getExtras()).
                getParcelable(QuantitiesAdapter.ITEM_KEY);

        if (itemQuantities == null) {
            throw new AssertionError("Null data item received!");
        } else {
            unitsRecyclerViews();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        super.onBackPressed();
        return false;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    private void unitsRecyclerViews() {
        RecyclerView unitsRV = findViewById(R.id.rv_units);

        //todo Update after adding a quantity
        switch (itemQuantities.getId()) {
            case "quantities_length":
                List<DataItemUnits> dataItemUnitLengthList = UnitLengthDataProvider.dataItemUnitsList;
                UnitsAdapter unitsAdapter = new UnitsAdapter(this, dataItemUnitLengthList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_area":
                List<DataItemUnits> dataItemUnitAreaList = UnitAreaDataProvider.dataItemUnitsList;
                unitsAdapter = new UnitsAdapter(this, dataItemUnitAreaList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_weight":
                List<DataItemUnits> dataItemUnitWeightList = UnitWeightDataProvider.dataItemUnitsList;
                unitsAdapter = new UnitsAdapter(this, dataItemUnitWeightList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_volume":
                List<DataItemUnits> dataItemUnitVolumeList = UnitVolumeDataProvider.dataItemUnitsList;
                unitsAdapter = new UnitsAdapter(this, dataItemUnitVolumeList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_temperature":
                List<DataItemUnits> dataItemUnitTemperatureList = UnitTemperatureDataProvider.dataItemUnitsList;
                unitsAdapter = new UnitsAdapter(this, dataItemUnitTemperatureList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_time":
                List<DataItemUnits> dataItemUnitTimeList = UnitTimeDataProvider.dataItemUnitsList;
                unitsAdapter = new UnitsAdapter(this, dataItemUnitTimeList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_speed":
                break;
            case "quantities_digital":
                List<DataItemUnits> dataItemUnitDigitalList = UnitDigitalDataProvider.dataItemUnitsList;
                unitsAdapter = new UnitsAdapter(this, dataItemUnitDigitalList, itemQuantities);
                unitsRV.setAdapter(unitsAdapter);
                break;
            case "quantities_age":
                break;
            case "quantities_binary":
                break;
            case "quantities_angle":
                break;
            case "quantities_pressure":
                break;
            case "quantities_voltage":
                break;
            case "quantities_current":
                break;
            case "quantities_power":
                break;
            case "quantities_flow":
                break;
            case "quantities_frequency":
                break;
            case "quantities_illuminance":
                break;
            case "quantities_energy":
                break;
            case "quantities_storage":
                break;
            case "quantities_force":
                break;
            case "quantities_sound":
                break;
            case "quantities_resistance":
                break;
            case "quantities_luminance":
                break;
            case "quantities_capacitance":
                break;
            case "quantities_surface_tension":
                break;
            case "quantities_density":
                break;
            case "quantities_torque":
                break;
        }
    }
}