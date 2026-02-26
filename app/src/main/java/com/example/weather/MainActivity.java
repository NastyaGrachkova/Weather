package com.example.weather;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioGroupCity;
    private RadioGroup radioGroupPeriod;

    private final City[] cities = {
            new City("Москва", "moscow", "4368"),
            new City("Санкт-Петербург", "sankt-peterburg", "4079"),
            new City("Казань", "kazan", "4364"),
            new City("Нижний Новгород", "nizhny-novgorod", "4355"),
            new City("Сочи", "sochi", "5233")
    };

    private final Period[] periods = {
            new Period("Сейчас", "now/"),
            new Period("На сегодня", ""),
            new Period("На завтра", "tomorrow/"),
            new Period("На 3 дня", "3-days/"),
            new Period("На 10 дней", "10-days/"),
            new Period("На месяц", "month/")
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroupCity = findViewById(R.id.radioGroupCity);
        radioGroupPeriod = findViewById(R.id.radioGroupPeriod);
        Button btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openBrowser();
            }
        });
    }

    private void openBrowser() {
        String fullUrl = buildUrl();
        if (fullUrl == null) {
            Toast.makeText(this, "Выберите город и период", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(fullUrl));
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "На устройстве не найдено приложения для открытия ссылок", Toast.LENGTH_LONG).show();
        }
    }

    private String buildUrl() {
        int selectedCityId = radioGroupCity.getCheckedRadioButtonId();
        int selectedPeriodId = radioGroupPeriod.getCheckedRadioButtonId();

        if (selectedCityId == -1 || selectedPeriodId == -1) {
            return null;
        }

        int cityIndex = -1;
        if (selectedCityId == R.id.radioMoscow) cityIndex = 0;
        else if (selectedCityId == R.id.radioSpb) cityIndex = 1;
        else if (selectedCityId == R.id.radioKazan) cityIndex = 2;
        else if (selectedCityId == R.id.radioNn) cityIndex = 3;
        else if (selectedCityId == R.id.radioSochi) cityIndex = 4;

        int periodIndex = -1;
        if (selectedPeriodId == R.id.radioNow) periodIndex = 0;
        else if (selectedPeriodId == R.id.radioToday) periodIndex = 1;
        else if (selectedPeriodId == R.id.radioTomorrow) periodIndex = 2;
        else if (selectedPeriodId == R.id.radio3days) periodIndex = 3;
        else if (selectedPeriodId == R.id.radio10days) periodIndex = 4;
        else if (selectedPeriodId == R.id.radioMonth) periodIndex = 5;

        City city = cities[cityIndex];
        Period period = periods[periodIndex];

        String baseUrl = "https://www.gismeteo.ru/weather-" + city.url + "-" + city.code + "/";
        return baseUrl + period.urlSuffix;
    }

    private static class City {
        String Name;
        String url;
        String code;

        City(String Name, String url, String code) {
            this.Name = Name;
            this.url = url;
            this.code = code;
        }
    }

    private static class Period {
        String Name;
        String urlSuffix;

        Period(String Name, String urlSuffix) {
            this.Name = Name;
            this.urlSuffix = urlSuffix;
        }
    }
}