// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class wvc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    public /* synthetic */ wvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        gwc gwcVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (dwcVar.c == 3 && (gwcVar = dwcVar.h) != null) {
                    gwcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        dwcVar.n = str;
                        dwcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!dwcVar.n.trim().isEmpty()) {
                    c cVar = dwcVar.b;
                    String trim = dwcVar.n.trim();
                    if (!trim.isEmpty() && dwcVar.h != null) {
                        am.r(dwcVar.m0);
                        am.r(dwcVar.l0);
                        Drawable drawable = null;
                        if (ybf.a == dwcVar) {
                            ybf.a = null;
                        }
                        lq3 lq3Var = dwcVar.f;
                        if (lq3Var != null) {
                            lq3Var.c();
                            dwcVar.f = null;
                        }
                        bp3 bp3Var = dwcVar.d;
                        if (bp3Var != null) {
                            bp3Var.d();
                            dwcVar.d = null;
                        }
                        dwcVar.e = null;
                        dwcVar.c = (byte) 3;
                        lf4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        dwcVar.h.setListening(false);
                        cVar.e();
                        if (dwcVar.H == null) {
                            dwcVar.H = trim;
                        }
                        boolean z = obj instanceof ho3;
                        dwcVar.h.setStyleLabel(z ? ((ho3) obj).a() : null);
                        gwc gwcVar2 = dwcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            ho3 ho3Var = (ho3) obj;
                            long j = ho3Var.b;
                            if (j != 0) {
                                drawable = pm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (ho3Var.d) {
                                drawable = new rc(chatActivityEnterView.getContext());
                                if (jwb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = jwb.G6;
                                    int i2 = ChatActivityEnterView.W7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        gwcVar2.setStyleIcon(drawable);
                        dwcVar.h.setReview(true);
                        dwcVar.h.setBusy(true);
                        cVar.f(obj, dwcVar.H, new wvc(dwcVar, b2));
                        am.g3(dwcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
