// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xad implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebd b;

    public /* synthetic */ xad(ebd ebdVar, byte b) {
        this.a = b;
        this.b = ebdVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        hbd hbdVar;
        int M0;
        byte b = this.a;
        byte b2 = 0;
        ebd ebdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (ebdVar.c == 3 && (hbdVar = ebdVar.h) != null) {
                    hbdVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        ebdVar.n = str;
                        ebdVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!ebdVar.n.trim().isEmpty()) {
                    c cVar = ebdVar.b;
                    String trim = ebdVar.n.trim();
                    if (!trim.isEmpty() && ebdVar.h != null) {
                        cn.r(ebdVar.s0);
                        cn.r(ebdVar.r0);
                        Drawable drawable = null;
                        if (orf.a == ebdVar) {
                            orf.a = null;
                        }
                        xu3 xu3Var = ebdVar.f;
                        if (xu3Var != null) {
                            xu3Var.c();
                            ebdVar.f = null;
                        }
                        lt3 lt3Var = ebdVar.d;
                        if (lt3Var != null) {
                            lt3Var.d();
                            ebdVar.d = null;
                        }
                        ebdVar.e = null;
                        ebdVar.c = (byte) 3;
                        tk4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        ebdVar.h.setListening(false);
                        cVar.e();
                        if (ebdVar.N == null) {
                            ebdVar.N = trim;
                        }
                        boolean z = obj instanceof ns3;
                        ebdVar.h.setStyleLabel(z ? ((ns3) obj).a() : null);
                        hbd hbdVar2 = ebdVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            ns3 ns3Var = (ns3) obj;
                            long j = ns3Var.b;
                            if (j != 0) {
                                drawable = rn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (ns3Var.d) {
                                drawable = new ud(chatActivityEnterView.getContext());
                                if (l8c.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = l8c.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        hbdVar2.setStyleIcon(drawable);
                        ebdVar.h.setReview(true);
                        ebdVar.h.setBusy(true);
                        cVar.f(obj, ebdVar.N, new xad(ebdVar, b2));
                        cn.h3(ebdVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
