// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vsc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btc b;

    public /* synthetic */ vsc(btc btcVar, byte b) {
        this.a = b;
        this.b = btcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        etc etcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        btc btcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (btcVar.c == 3 && (etcVar = btcVar.h) != null) {
                    etcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        btcVar.n = str;
                        btcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!btcVar.n.trim().isEmpty()) {
                    c cVar = btcVar.b;
                    String trim = btcVar.n.trim();
                    if (!trim.isEmpty() && btcVar.h != null) {
                        gl.r(btcVar.m0);
                        gl.r(btcVar.l0);
                        Drawable drawable = null;
                        if (n8f.a == btcVar) {
                            n8f.a = null;
                        }
                        ip3 ip3Var = btcVar.f;
                        if (ip3Var != null) {
                            ip3Var.c();
                            btcVar.f = null;
                        }
                        xn3 xn3Var = btcVar.d;
                        if (xn3Var != null) {
                            xn3Var.d();
                            btcVar.d = null;
                        }
                        btcVar.e = null;
                        btcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        btcVar.h.setListening(false);
                        cVar.e();
                        if (btcVar.H == null) {
                            btcVar.H = trim;
                        }
                        boolean z = obj instanceof gn3;
                        btcVar.h.setStyleLabel(z ? ((gn3) obj).a() : null);
                        etc etcVar2 = btcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            gn3 gn3Var = (gn3) obj;
                            long j = gn3Var.b;
                            if (j != 0) {
                                drawable = vl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (gn3Var.d) {
                                drawable = new gc(chatActivityEnterView.getContext());
                                if (etb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = etb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        etcVar2.setStyleIcon(drawable);
                        btcVar.h.setReview(true);
                        btcVar.h.setBusy(true);
                        cVar.f(obj, btcVar.H, new vsc(btcVar, b2));
                        gl.e3(btcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
