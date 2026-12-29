package com.atacan.izmir.opendata;

import com.atacan.izmir.opendata.client.ApiClient;
import com.atacan.izmir.opendata.monitoring.HealthChecker;
import com.atacan.izmir.opendata.monitoring.HealthReport;
import com.atacan.izmir.opendata.service.afetler.AfetlerService;
import com.atacan.izmir.opendata.service.afetler.AfetlerServiceImpl;
import com.atacan.izmir.opendata.service.bisim.BisimService;
import com.atacan.izmir.opendata.service.bisim.BisimServiceImpl;
import com.atacan.izmir.opendata.service.ckan.CkanService;
import com.atacan.izmir.opendata.service.ckan.CkanServiceImpl;
import com.atacan.izmir.opendata.service.cografi.CografiService;
import com.atacan.izmir.opendata.service.cografi.CografiServiceImpl;
import com.atacan.izmir.opendata.service.eczaneler.EczanelerService;
import com.atacan.izmir.opendata.service.eczaneler.EczanelerServiceImpl;
import com.atacan.izmir.opendata.service.egitim.EgitimService;
import com.atacan.izmir.opendata.service.egitim.EgitimServiceImpl;
import com.atacan.izmir.opendata.service.eshot.EshotService;
import com.atacan.izmir.opendata.service.eshot.EshotServiceImpl;
import com.atacan.izmir.opendata.service.etkinlikler.EtkinliklerService;
import com.atacan.izmir.opendata.service.etkinlikler.EtkinliklerServiceImpl;
import com.atacan.izmir.opendata.service.hizmet.HizmetService;
import com.atacan.izmir.opendata.service.hizmet.HizmetServiceImpl;
import com.atacan.izmir.opendata.service.iklim.IklimService;
import com.atacan.izmir.opendata.service.iklim.IklimServiceImpl;
import com.atacan.izmir.opendata.service.izban.IzbanService;
import com.atacan.izmir.opendata.service.izban.IzbanServiceImpl;
import com.atacan.izmir.opendata.service.izmirimkart.IzmirimkartService;
import com.atacan.izmir.opendata.service.izmirimkart.IzmirimkartServiceImpl;
import com.atacan.izmir.opendata.service.izsu.IzsuService;
import com.atacan.izmir.opendata.service.izsu.IzsuServiceImpl;
import com.atacan.izmir.opendata.service.iztek.IztekService;
import com.atacan.izmir.opendata.service.iztek.IztekServiceImpl;
import com.atacan.izmir.opendata.service.kamu.KamuService;
import com.atacan.izmir.opendata.service.kamu.KamuServiceImpl;
import com.atacan.izmir.opendata.service.kutuphane.KutuphaneService;
import com.atacan.izmir.opendata.service.kutuphane.KutuphaneServiceImpl;
import com.atacan.izmir.opendata.service.metro.MetroService;
import com.atacan.izmir.opendata.service.metro.MetroServiceImpl;
import com.atacan.izmir.opendata.service.muhtarliklar.MuhtarliklarService;
import com.atacan.izmir.opendata.service.muhtarliklar.MuhtarliklarServiceImpl;
import com.atacan.izmir.opendata.service.otopark.OtoparkService;
import com.atacan.izmir.opendata.service.otopark.OtoparkServiceImpl;
import com.atacan.izmir.opendata.service.pazarlar.PazarlarService;
import com.atacan.izmir.opendata.service.pazarlar.PazarlarServiceImpl;
import com.atacan.izmir.opendata.service.plaj.PlajService;
import com.atacan.izmir.opendata.service.plaj.PlajServiceImpl;
import com.atacan.izmir.opendata.service.saglik.SaglikService;
import com.atacan.izmir.opendata.service.saglik.SaglikServiceImpl;
import com.atacan.izmir.opendata.service.sosyal.SosyalService;
import com.atacan.izmir.opendata.service.sosyal.SosyalServiceImpl;
import com.atacan.izmir.opendata.service.spor.SporService;
import com.atacan.izmir.opendata.service.spor.SporServiceImpl;
import com.atacan.izmir.opendata.service.taksi.TaksiService;
import com.atacan.izmir.opendata.service.taksi.TaksiServiceImpl;
import com.atacan.izmir.opendata.service.tarihi.TarihiService;
import com.atacan.izmir.opendata.service.tarihi.TarihiServiceImpl;
import com.atacan.izmir.opendata.service.trafik.TrafikService;
import com.atacan.izmir.opendata.service.trafik.TrafikServiceImpl;
import com.atacan.izmir.opendata.service.tramvay.TramvayService;
import com.atacan.izmir.opendata.service.tramvay.TramvayServiceImpl;
import com.atacan.izmir.opendata.service.tren.TrenService;
import com.atacan.izmir.opendata.service.tren.TrenServiceImpl;
import com.atacan.izmir.opendata.service.vapur.VapurService;
import com.atacan.izmir.opendata.service.vapur.VapurServiceImpl;
import com.atacan.izmir.opendata.service.wizmirnet.WizmirnetService;
import com.atacan.izmir.opendata.service.wizmirnet.WizmirnetServiceImpl;

class IzmirDataClientImpl implements IzmirDataClient {

  private final ApiClient apiClient;
  private final PlajService plajService;
  private final SosyalService sosyalService;
  private final BisimService bisimService;
  private final VapurService vapurService;
  private final MetroService metroService;
  private final SporService sporService;
  private final KutuphaneService kutuphaneService;
  private final KamuService kamuService;
  private final MuhtarliklarService muhtarliklarService;
  private final IzsuService izsuService;
  private final TaksiService taksiService;
  private final CografiService cografiService;
  private final HizmetService hizmetService;
  private final IztekService iztekService;
  private final EshotService eshotService;
  private final AfetlerService afetlerService;
  private final TrenService trenService;
  private final IzmirimkartService izmirimkartService;
  private final PazarlarService pazarlarService;
  private final OtoparkService otoparkService;
  private final TrafikService trafikService;
  private final TramvayService tramvayService;
  private final IklimService iklimService;
  private final WizmirnetService wizmirnetService;
  private final SaglikService saglikService;
  private final TarihiService tarihiService;
  private final IzbanService izbanService;
  private final EgitimService egitimService;
  private final EczanelerService eczanelerService;
  private final EtkinliklerService etkinliklerService;
  private final CkanService ckanService;

  public IzmirDataClientImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
    this.plajService = new PlajServiceImpl(apiClient);
    this.sosyalService = new SosyalServiceImpl(apiClient);
    this.bisimService = new BisimServiceImpl(apiClient);
    this.vapurService = new VapurServiceImpl(apiClient);
    this.metroService = new MetroServiceImpl(apiClient);
    this.sporService = new SporServiceImpl(apiClient);
    this.kutuphaneService = new KutuphaneServiceImpl(apiClient);
    this.kamuService = new KamuServiceImpl(apiClient);
    this.muhtarliklarService = new MuhtarliklarServiceImpl(apiClient);
    this.izsuService = new IzsuServiceImpl(apiClient);
    this.taksiService = new TaksiServiceImpl(apiClient);
    this.cografiService = new CografiServiceImpl(apiClient);
    this.hizmetService = new HizmetServiceImpl(apiClient);
    this.iztekService = new IztekServiceImpl(apiClient);
    this.eshotService = new EshotServiceImpl(apiClient);
    this.afetlerService = new AfetlerServiceImpl(apiClient);
    this.trenService = new TrenServiceImpl(apiClient);
    this.izmirimkartService = new IzmirimkartServiceImpl(apiClient);
    this.pazarlarService = new PazarlarServiceImpl(apiClient);
    this.otoparkService = new OtoparkServiceImpl(apiClient);
    this.trafikService = new TrafikServiceImpl(apiClient);
    this.tramvayService = new TramvayServiceImpl(apiClient);
    this.iklimService = new IklimServiceImpl(apiClient);
    this.wizmirnetService = new WizmirnetServiceImpl(apiClient);
    this.saglikService = new SaglikServiceImpl(apiClient);
    this.tarihiService = new TarihiServiceImpl(apiClient);
    this.izbanService = new IzbanServiceImpl(apiClient);
    this.egitimService = new EgitimServiceImpl(apiClient);
    this.eczanelerService = new EczanelerServiceImpl(apiClient);
    this.etkinliklerService = new EtkinliklerServiceImpl(apiClient);
    this.ckanService = new CkanServiceImpl(apiClient);
  }

  @Override
  public PlajService plaj() {
    return this.plajService;
  }

  @Override
  public SosyalService sosyal() {
    return this.sosyalService;
  }

  @Override
  public BisimService bisim() {
    return this.bisimService;
  }

  @Override
  public VapurService vapur() {
    return this.vapurService;
  }

  @Override
  public MetroService metro() {
    return this.metroService;
  }

  @Override
  public SporService spor() {
    return this.sporService;
  }

  @Override
  public KutuphaneService kutuphane() {
    return this.kutuphaneService;
  }

  @Override
  public KamuService kamu() {
    return this.kamuService;
  }

  @Override
  public MuhtarliklarService muhtarliklar() {
    return this.muhtarliklarService;
  }

  @Override
  public IzsuService izsu() {
    return this.izsuService;
  }

  @Override
  public TaksiService taksi() {
    return this.taksiService;
  }

  @Override
  public CografiService cografi() {
    return this.cografiService;
  }

  @Override
  public HizmetService hizmet() {
    return this.hizmetService;
  }

  @Override
  public IztekService iztek() {
    return this.iztekService;
  }

  @Override
  public EshotService eshot() {
    return this.eshotService;
  }

  @Override
  public AfetlerService afetler() {
    return this.afetlerService;
  }

  @Override
  public TrenService tren() {
    return this.trenService;
  }

  @Override
  public IzmirimkartService izmirimkart() {
    return this.izmirimkartService;
  }

  @Override
  public PazarlarService pazarlar() {
    return this.pazarlarService;
  }

  @Override
  public OtoparkService otopark() {
    return this.otoparkService;
  }

  @Override
  public TrafikService trafik() {
    return this.trafikService;
  }

  @Override
  public TramvayService tramvay() {
    return this.tramvayService;
  }

  @Override
  public IklimService iklim() {
    return this.iklimService;
  }

  @Override
  public WizmirnetService wizmirnet() {
    return this.wizmirnetService;
  }

  @Override
  public SaglikService saglik() {
    return this.saglikService;
  }

  @Override
  public TarihiService tarihi() {
    return this.tarihiService;
  }

  @Override
  public IzbanService izban() {
    return this.izbanService;
  }

  @Override
  public EgitimService egitim() {
    return this.egitimService;
  }

  @Override
  public EczanelerService eczaneler() {
    return this.eczanelerService;
  }

  @Override
  public EtkinliklerService etkinlikler() {
    return this.etkinliklerService;
  }

  @Override
  public CkanService ckan() {
    return this.ckanService;
  }

  @Override
  public void clearCache() {
    this.apiClient.clearCache();
  }

  @Override
  public HealthReport checkHealth() {
    return new HealthChecker(this).checkAll();
  }
}
