package com.atacan.izmir.opendata;

import com.atacan.izmir.opendata.monitoring.HealthReport;
import com.atacan.izmir.opendata.service.afetler.AfetlerService;
import com.atacan.izmir.opendata.service.bisim.BisimService;
import com.atacan.izmir.opendata.service.ckan.CkanService;
import com.atacan.izmir.opendata.service.cografi.CografiService;
import com.atacan.izmir.opendata.service.eczaneler.EczanelerService;
import com.atacan.izmir.opendata.service.egitim.EgitimService;
import com.atacan.izmir.opendata.service.eshot.EshotService;
import com.atacan.izmir.opendata.service.etkinlikler.EtkinliklerService;
import com.atacan.izmir.opendata.service.hizmet.HizmetService;
import com.atacan.izmir.opendata.service.iklim.IklimService;
import com.atacan.izmir.opendata.service.izban.IzbanService;
import com.atacan.izmir.opendata.service.izmirimkart.IzmirimkartService;
import com.atacan.izmir.opendata.service.izsu.IzsuService;
import com.atacan.izmir.opendata.service.iztek.IztekService;
import com.atacan.izmir.opendata.service.kamu.KamuService;
import com.atacan.izmir.opendata.service.kutuphane.KutuphaneService;
import com.atacan.izmir.opendata.service.metro.MetroService;
import com.atacan.izmir.opendata.service.muhtarliklar.MuhtarliklarService;
import com.atacan.izmir.opendata.service.otopark.OtoparkService;
import com.atacan.izmir.opendata.service.pazarlar.PazarlarService;
import com.atacan.izmir.opendata.service.plaj.PlajService;
import com.atacan.izmir.opendata.service.saglik.SaglikService;
import com.atacan.izmir.opendata.service.sosyal.SosyalService;
import com.atacan.izmir.opendata.service.spor.SporService;
import com.atacan.izmir.opendata.service.taksi.TaksiService;
import com.atacan.izmir.opendata.service.tarihi.TarihiService;
import com.atacan.izmir.opendata.service.trafik.TrafikService;
import com.atacan.izmir.opendata.service.tramvay.TramvayService;
import com.atacan.izmir.opendata.service.tren.TrenService;
import com.atacan.izmir.opendata.service.vapur.VapurService;
import com.atacan.izmir.opendata.service.wizmirnet.WizmirnetService;

public interface IzmirDataClient {
  PlajService plaj();

  SosyalService sosyal();

  BisimService bisim();

  VapurService vapur();

  MetroService metro();

  SporService spor();

  KutuphaneService kutuphane();

  KamuService kamu();

  MuhtarliklarService muhtarliklar();

  IzsuService izsu();

  TaksiService taksi();

  CografiService cografi();

  HizmetService hizmet();

  IztekService iztek();

  EshotService eshot();

  AfetlerService afetler();

  TrenService tren();

  IzmirimkartService izmirimkart();

  PazarlarService pazarlar();

  OtoparkService otopark();

  TrafikService trafik();

  TramvayService tramvay();

  IklimService iklim();

  WizmirnetService wizmirnet();

  SaglikService saglik();

  TarihiService tarihi();

  IzbanService izban();

  EgitimService egitim();

  EczanelerService eczaneler();

  EtkinliklerService etkinlikler();

  CkanService ckan();

  void clearCache();

  HealthReport checkHealth();
}
