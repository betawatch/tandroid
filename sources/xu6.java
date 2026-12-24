// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xu6 implements fyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f38 b;

    public /* synthetic */ xu6(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:114|(11:116|117|118|119|(1:121)(2:132|(1:134)(2:(1:169)(6:140|(1:150)|151|(2:153|(1:155)(2:156|(1:158)))|159|(2:161|(1:163))(2:165|(1:168)))|164))|122|123|124|125|(1:127)|128)|172|119|(0)(0)|122|123|124|125|(0)|128) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0293  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // fyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        fi7 fi7Var;
        fi7 fi7Var2;
        boolean z3;
        a01 a01Var;
        int i3;
        rp2 rp2Var;
        byte b = this.a;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                dv6 dv6Var = (dv6) f38Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                vj6 vj6Var = dv6Var.n;
                ev6 ev6Var = dv6Var.m0;
                dv6Var.l0 = null;
                dv6Var.k0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (ev6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            hwc h = hwc.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == ev6Var.I) {
                                if (hwc.w0 != i4) {
                                    ((LaunchActivity) ev6Var.getParentActivity()).P0(i4);
                                }
                                ev6Var.finishFragment();
                                ev6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = g41.a;
                            d61.b0(ev6Var).f0(str2, false);
                            break;
                        } else {
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            i = ((e) ev6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new yu6(dv6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        ev6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (vj6Var != null && "CANCELLED".equals(str2)) {
                    vj6Var.setText(cn.H2(cn.R2(xo6.M0(2131744356, null), -1, 0, new tu6(dv6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) f38Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    i01 i01Var = new i01(1, photoViewer.z2, (Context) photoViewer.H, false);
                    i01Var.o0(-14933463);
                    i01Var.F(-14933463);
                    if (url.startsWith("video?")) {
                        try {
                            i2 = Integer.parseInt(url.substring(url.indexOf(63) + 1));
                        } catch (Throwable unused) {
                        }
                        if (!url.startsWith("mailto:")) {
                            str = url.substring(7);
                            z2 = false;
                            z3 = 1;
                        } else if (url.startsWith("tel:")) {
                            str = url.substring(4);
                            z2 = true;
                            z3 = 1;
                        } else {
                            if (i2 < 0 || (fi7Var = photoViewer.V4) == null || fi7Var.r1) {
                                z = true;
                            } else {
                                if (!fi7.X4(fi7Var.k) && !photoViewer.V4.s4() && !fi7.d5(photoViewer.V4.k) && !photoViewer.V4.U3() && (fi7Var2 = photoViewer.V4.C) != null) {
                                    fi7Var = fi7Var2;
                                }
                                long E0 = fi7.E0(fi7Var.k);
                                int i1 = fi7Var.i1();
                                TLRPC.MessageFwdHeader messageFwdHeader = fi7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        E0 = fi7.F1(peer);
                                        i1 = fi7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            E0 = fi7.F1(peer2);
                                            i1 = fi7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = km3.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = hh2.K(pq7.v1(i5).N0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + i1 + "?t=" + cn.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(E0));
                                    String p = uwc.p(a2);
                                    z = z5;
                                    z = z5;
                                    if (a2 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + i1 + "?t=" + cn.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        i01Var.R = str;
                        i01Var.S = false;
                        String M0 = xo6.M0(2131747379, null);
                        String M02 = xo6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: jr8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.c1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    cn.g(str3);
                                    String M03 = z2 ? xo6.M0(2131746857, "PhoneCopied") : str3.startsWith("#") ? xo6.M0(2131749001, "HashtagCopied") : str3.startsWith("@") ? xo6.M0(2131743111, "UsernameCopied") : xo6.M0(2131748557, "LinkCopied");
                                    if (cn.G3()) {
                                        new d61(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        i01Var.O = charSequenceArr;
                        i01Var.N = onClickListener;
                        i01Var.J0 = new rf(runnable, (byte) 2);
                        i01Var.s = z3;
                        i01Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        i01Var.s0(0, -1, -1);
                        i01Var.s0(1, -1, -1);
                        i01Var.o0(-14933463);
                        a01Var = i01Var.n0;
                        if (a01Var != null) {
                            a01Var.setTextColor(-7697782);
                        }
                        i01Var.j0 = true;
                        i01Var.h = true;
                        cn.s3(i01Var, -14933463, false, null);
                        cn.m3(i01Var, false);
                        i01Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    i01Var.R = str;
                    i01Var.S = false;
                    String M03 = xo6.M0(2131747379, null);
                    String M022 = xo6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: jr8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.c1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                cn.g(str3);
                                String M032 = z2 ? xo6.M0(2131746857, "PhoneCopied") : str3.startsWith("#") ? xo6.M0(2131749001, "HashtagCopied") : str3.startsWith("@") ? xo6.M0(2131743111, "UsernameCopied") : xo6.M0(2131748557, "LinkCopied");
                                if (cn.G3()) {
                                    new d61(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    i01Var.O = charSequenceArr2;
                    i01Var.N = onClickListener2;
                    i01Var.J0 = new rf(runnable, (byte) 2);
                    i01Var.s = z3;
                    i01Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    i01Var.s0(0, -1, -1);
                    i01Var.s0(1, -1, -1);
                    i01Var.o0(-14933463);
                    a01Var = i01Var.n0;
                    if (a01Var != null) {
                    }
                    i01Var.j0 = true;
                    i01Var.h = true;
                    cn.s3(i01Var, -14933463, false, null);
                    cn.m3(i01Var, false);
                    i01Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                svb svbVar = (svb) f38Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (svbVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && svbVar.t2 == null && !svbVar.a0 && svbVar.I()) {
                    svbVar.L1 = null;
                    svbVar.M1 = null;
                    svbVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + svbVar.E0.getFilledCount() > svbVar.E0.getTotalCount()) {
                            int size = arrayList.size() + svbVar.E0.getFilledCount();
                            ArrayList a = rp2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    rp2Var = (rp2) obj4;
                                    if (rp2Var.e.size() >= size) {
                                    }
                                } else {
                                    rp2Var = null;
                                }
                            }
                            hvb hvbVar = svbVar.E0;
                            if (rp2Var == null) {
                                hvbVar.o(null);
                                svbVar.E0.b();
                                svbVar.M0.setSelected((rp2) null);
                                yub yubVar = svbVar.F0;
                                if (yubVar != null) {
                                    yubVar.recordHevc = !svbVar.E0.i();
                                }
                                svbVar.M0.a(false, true);
                                svbVar.m0(true);
                                break;
                            } else {
                                svbVar.D0 = rp2Var;
                                hvbVar.o(rp2Var);
                                svbVar.M0.setSelected(rp2Var);
                                int indexOf = rp2.a().indexOf(rp2Var);
                                if (indexOf >= 0) {
                                    svbVar.M0.a.B0(indexOf);
                                }
                                yub yubVar2 = svbVar.F0;
                                if (yubVar2 != null) {
                                    yubVar2.recordHevc = !svbVar.E0.i();
                                }
                                svbVar.K0.setDrawable(new sp2(rp2Var, false));
                                svbVar.c0(svbVar.L0, svbVar.M0.e, true);
                                svbVar.S0.e(true, svbVar.E0.i() ? svbVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    svbVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            bsb l2 = bsb.l((a27) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = svbVar.z0;
                            l2.K0 = svbVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (svbVar.O1 == null) {
                                    svbVar.O1 = l2;
                                } else {
                                    if (svbVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        svbVar.L1 = arrayList3;
                                        arrayList3.add(svbVar.O1);
                                    }
                                    if (svbVar.L1.size() < 10) {
                                        svbVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (svbVar.E0.l(l2)) {
                                svbVar.O1 = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (svbVar.L1 != null) {
                        svbVar.i0(false, true);
                        svbVar.U0.a(svbVar.S1);
                        nn9 nn9Var = svbVar.S0;
                        boolean z6 = svbVar.S1 == 1;
                        nn9Var.r0 = -1.0f;
                        nn9Var.s0 = z6;
                        nn9Var.invalidate();
                        svbVar.M1 = new ArrayList();
                        svbVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < svbVar.L1.size(); i8 = yz6.e(i8, i8, 1, svbVar.N1)) {
                            svbVar.M1.add(Integer.valueOf(i8));
                        }
                        svbVar.E0.n(null);
                        svbVar.M0.a(false, true);
                        svbVar.m0(true);
                        svbVar.d(false);
                        svbVar.J(1, true);
                        oub oubVar = svbVar.h1;
                        if (oubVar != null) {
                            j57 j57Var = oubVar.h;
                            if (!oubVar.M && !oubVar.Q && (i3 = pq7.f1().getInt("multistorieshint", 0)) < 3) {
                                pq7.f1().edit().putInt("multistorieshint", i3 + 1).apply();
                                cn.r(j57Var);
                                oubVar.M = true;
                                oubVar.invalidate();
                                cn.h3(j57Var, 5500L);
                            }
                        }
                        p35 p35Var = svbVar.Q0;
                        if (p35Var != null) {
                            svbVar.p2 = p35Var.e.d0();
                            svbVar.q2 = svbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        bsb bsbVar = svbVar.O1;
                        if (bsbVar != null) {
                            bsbVar.A();
                        }
                        svbVar.M0.a(false, true);
                        svbVar.m0(true);
                        svbVar.d(false);
                        p35 p35Var2 = svbVar.Q0;
                        if (p35Var2 != null) {
                            svbVar.p2 = p35Var2.e.d0();
                            svbVar.q2 = svbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
