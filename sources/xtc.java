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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xtc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xtc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y9d y9dVar;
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
                if (!zVar.A && (y9dVar = zVar.R) != null) {
                    if (i != 19) {
                        edf edfVar = y9dVar.d;
                        if (edfVar == null) {
                            y9dVar.b(3, null, j);
                            break;
                        } else {
                            edfVar.getClass();
                            p9d g = s9d.g(y9dVar);
                            if (g != null && g.i && (!z || s9d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                s9d.x(g, y9dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                y9dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (y9dVar.d == null) {
                        y9dVar.b(3, null, j);
                        break;
                    } else {
                        p9d g2 = s9d.g(y9dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = xi7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !s9d.G(g2) || user == null || !user.bot) {
                                    y9dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    iwb resourceProvider = S.getResourceProvider();
                                    o9d o9dVar = new o9d(g2, y9dVar, j, bytes);
                                    ArrayList arrayList = ab5.a;
                                    xa5 xa5Var = new xa5(new boolean[]{false}, o9dVar);
                                    c D = c.D(i2);
                                    boolean[] zArr = {false};
                                    ou ouVar = new ou((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) xa5Var, (byte) 7);
                                    if (!D.P()) {
                                        ab5.a.add(ouVar);
                                        D.D0(ouVar);
                                        bm.g3(new ii4((Object) ouVar, (Object) zArr, (Object) xa5Var, (byte) 18), 10000L);
                                        break;
                                    } else {
                                        ouVar.run();
                                        break;
                                    }
                                } else {
                                    y9dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        y9dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ xtc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
