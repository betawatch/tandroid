// default package

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xsc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xsc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z8d z8dVar;
        TLRPC.User user;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (TL_phone.PhoneCall) this.f, (Context) this.h, this.b, this.c, this.d);
                break;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (z8dVar = zVar.R) != null) {
                    byte b = 19;
                    if (i != 19) {
                        fcf fcfVar = z8dVar.d;
                        if (fcfVar == null) {
                            z8dVar.b(3, null, j);
                            break;
                        } else {
                            fcfVar.getClass();
                            q8d g = t8d.g(z8dVar);
                            if (g != null && g.i && (!z || t8d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                t8d.x(g, z8dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                z8dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (z8dVar.d == null) {
                        z8dVar.b(3, null, j);
                        break;
                    } else {
                        q8d g2 = t8d.g(z8dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = kh7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !t8d.G(g2) || user == null || !user.bot) {
                                    z8dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    hvb resourceProvider = S.getResourceProvider();
                                    p8d p8dVar = new p8d(g2, z8dVar, j, bytes);
                                    ArrayList arrayList = p95.a;
                                    m95 m95Var = new m95(new boolean[]{false}, p8dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    eu euVar = new eu((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) m95Var, (byte) 7);
                                    if (!D.P()) {
                                        p95.a.add(euVar);
                                        D.D0(euVar);
                                        pl.f3(new ai4(euVar, zArr, m95Var, b), 10000L);
                                        break;
                                    } else {
                                        euVar.run();
                                        break;
                                    }
                                } else {
                                    z8dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        z8dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ xsc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
