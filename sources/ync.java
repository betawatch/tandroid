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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ync implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ync(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n3d n3dVar;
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
                if (!zVar.A && (n3dVar = zVar.R) != null) {
                    if (i != 19) {
                        w6f w6fVar = n3dVar.d;
                        if (w6fVar == null) {
                            n3dVar.b(3, null, j);
                            break;
                        } else {
                            w6fVar.getClass();
                            e3d g = h3d.g(n3dVar);
                            if (g != null && g.i && (!z || h3d.G(g))) {
                                TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                                tL_widgetQueryTypeData.with_wallet = z;
                                h3d.x(g, n3dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                                break;
                            } else {
                                n3dVar.b(3, null, j);
                                break;
                            }
                        }
                    } else if (n3dVar.d == null) {
                        n3dVar.b(3, null, j);
                        break;
                    } else {
                        e3d g2 = h3d.g(n3dVar);
                        if (g2 != null) {
                            long j2 = g2.n;
                            if (j2 != 0) {
                                user = ce7.s1(g2.b).X1(Long.valueOf(j2));
                                e S = LaunchActivity.S();
                                if (g2 != null || !h3d.G(g2) || user == null || !user.bot) {
                                    n3dVar.b(5, null, j);
                                    break;
                                } else if (S != null && S.getContext() != null) {
                                    byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                    Context context = S.getContext();
                                    int i2 = g2.b;
                                    kqb resourceProvider = S.getResourceProvider();
                                    d3d d3dVar = new d3d(g2, n3dVar, j, bytes);
                                    ArrayList arrayList = l65.a;
                                    i65 i65Var = new i65(new boolean[]{false}, d3dVar);
                                    c C = c.C(i2);
                                    boolean[] zArr = {false};
                                    rt rtVar = new rt((Object) zArr, (Object) context, i2, (Object) user, (Object) jSONObject, (Object) resourceProvider, (Object) i65Var, (byte) 7);
                                    if (!C.M()) {
                                        l65.a.add(rtVar);
                                        C.A0(rtVar);
                                        gl.e3(new of4((Object) rtVar, (Object) zArr, (Object) i65Var, (byte) 20), 10000L);
                                        break;
                                    } else {
                                        rtVar.run();
                                        break;
                                    }
                                } else {
                                    n3dVar.b(3, null, j);
                                    break;
                                }
                            }
                        }
                        user = null;
                        e S2 = LaunchActivity.S();
                        if (g2 != null) {
                        }
                        n3dVar.b(5, null, j);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ync(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
