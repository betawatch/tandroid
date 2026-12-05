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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl6 implements akc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;

    public /* synthetic */ vl6(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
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
    @Override // akc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        e97 e97Var;
        e97 e97Var2;
        boolean z3;
        dy0 dy0Var;
        int i3;
        rm2 rm2Var;
        byte b = this.a;
        byte b2 = 3;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                cm6 cm6Var = (cm6) nt7Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                ya6 ya6Var = cm6Var.n;
                dm6 dm6Var = cm6Var.h0;
                cm6Var.g0 = null;
                cm6Var.f0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (dm6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            nic h = nic.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == dm6Var.F) {
                                if (nic.t0 != i4) {
                                    ((LaunchActivity) dm6Var.getParentActivity()).N0(i4);
                                }
                                dm6Var.finishFragment();
                                dm6Var.y1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = e21.a;
                            c41.b0(dm6Var).f0(str2, false);
                            break;
                        } else {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i = ((e) dm6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(getpassword, new wl6(cm6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        dm6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (ya6Var != null && "CANCELLED".equals(str2)) {
                    ya6Var.setText(pl.F2(pl.P2(ag6.M0(2131744504, null), -1, 0, new sl6(cm6Var, b2), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) nt7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    ly0 ly0Var = new ly0(1, photoViewer.w2, (Context) photoViewer.E, false);
                    ly0Var.o0(-14933463);
                    ly0Var.G(-14933463);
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
                            if (i2 < 0 || (e97Var = photoViewer.S4) == null || e97Var.r1) {
                                z = true;
                            } else {
                                if (!e97.L4(e97Var.k) && !photoViewer.S4.h4() && !e97.R4(photoViewer.S4.k) && !photoViewer.S4.J3() && (e97Var2 = photoViewer.S4.C) != null) {
                                    e97Var = e97Var2;
                                }
                                long B0 = e97.B0(e97Var.k);
                                int f1 = e97Var.f1();
                                TLRPC.MessageFwdHeader messageFwdHeader = e97Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        B0 = e97.C1(peer);
                                        f1 = e97Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            B0 = e97.C1(peer2);
                                            f1 = e97Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = uh3.y(B0);
                                int i5 = photoViewer.U;
                                boolean z5 = true;
                                if (y) {
                                    String K = ne2.K(kh7.s1(i5).M0(Long.valueOf(-B0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + f1 + "?t=" + pl.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User X1 = kh7.s1(i5).X1(Long.valueOf(B0));
                                    String p = bjc.p(X1);
                                    z = z5;
                                    z = z5;
                                    if (X1 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + f1 + "?t=" + pl.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        ly0Var.O = str;
                        ly0Var.P = false;
                        String M0 = ag6.M0(2131747491, null);
                        String M02 = ag6.M0(2131751719, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: vg8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.e9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.b1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    pl.g(str3);
                                    String M03 = z2 ? ag6.M0(2131746969, "PhoneCopied") : str3.startsWith("#") ? ag6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? ag6.M0(2131743261, "UsernameCopied") : ag6.M0(2131748664, "LinkCopied");
                                    if (pl.E3()) {
                                        new c41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        ly0Var.L = charSequenceArr;
                        ly0Var.K = onClickListener;
                        ly0Var.G0 = new ce(runnable, (byte) 2);
                        ly0Var.s = z3;
                        ly0Var.show();
                        photoViewer.f0.performHapticFeedback(0, 2);
                        ly0Var.s0(0, -1, -1);
                        ly0Var.s0(1, -1, -1);
                        ly0Var.o0(-14933463);
                        dy0Var = ly0Var.k0;
                        if (dy0Var != null) {
                            dy0Var.setTextColor(-7697782);
                        }
                        ly0Var.g0 = true;
                        ly0Var.h = true;
                        pl.q3(ly0Var, -14933463, false, null);
                        pl.k3(ly0Var, false);
                        ly0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    ly0Var.O = str;
                    ly0Var.P = false;
                    String M03 = ag6.M0(2131747491, null);
                    String M022 = ag6.M0(2131751719, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: vg8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.e9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.b1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                pl.g(str3);
                                String M032 = z2 ? ag6.M0(2131746969, "PhoneCopied") : str3.startsWith("#") ? ag6.M0(2131749108, "HashtagCopied") : str3.startsWith("@") ? ag6.M0(2131743261, "UsernameCopied") : ag6.M0(2131748664, "LinkCopied");
                                if (pl.E3()) {
                                    new c41(photoViewer2.f0, photoViewer2.w2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    ly0Var.L = charSequenceArr2;
                    ly0Var.K = onClickListener2;
                    ly0Var.G0 = new ce(runnable, (byte) 2);
                    ly0Var.s = z3;
                    ly0Var.show();
                    photoViewer.f0.performHapticFeedback(0, 2);
                    ly0Var.s0(0, -1, -1);
                    ly0Var.s0(1, -1, -1);
                    ly0Var.o0(-14933463);
                    dy0Var = ly0Var.k0;
                    if (dy0Var != null) {
                    }
                    ly0Var.g0 = true;
                    ly0Var.h = true;
                    pl.q3(ly0Var, -14933463, false, null);
                    pl.k3(ly0Var, false);
                    ly0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                bjb bjbVar = (bjb) nt7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (bjbVar.g0 == 0 && arrayList != null && !arrayList.isEmpty() && bjbVar.q2 == null && !bjbVar.X && bjbVar.I()) {
                    bjbVar.I1 = null;
                    bjbVar.J1 = null;
                    bjbVar.K1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + bjbVar.B0.getFilledCount() > bjbVar.B0.getTotalCount()) {
                            int size = arrayList.size() + bjbVar.B0.getFilledCount();
                            ArrayList a = rm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    rm2Var = (rm2) obj4;
                                    if (rm2Var.e.size() >= size) {
                                    }
                                } else {
                                    rm2Var = null;
                                }
                            }
                            pib pibVar = bjbVar.B0;
                            if (rm2Var == null) {
                                pibVar.o(null);
                                bjbVar.B0.b();
                                bjbVar.J0.setSelected((rm2) null);
                                gib gibVar = bjbVar.C0;
                                if (gibVar != null) {
                                    gibVar.recordHevc = !bjbVar.B0.i();
                                }
                                bjbVar.J0.a(false, true);
                                bjbVar.m0(true);
                                break;
                            } else {
                                bjbVar.A0 = rm2Var;
                                pibVar.o(rm2Var);
                                bjbVar.J0.setSelected(rm2Var);
                                int indexOf = rm2.a().indexOf(rm2Var);
                                if (indexOf >= 0) {
                                    bjbVar.J0.a.z0(indexOf);
                                }
                                gib gibVar2 = bjbVar.C0;
                                if (gibVar2 != null) {
                                    gibVar2.recordHevc = !bjbVar.B0.i();
                                }
                                bjbVar.H0.setDrawable(new sm2(rm2Var, false));
                                bjbVar.c0(bjbVar.I0, bjbVar.J0.e, true);
                                bjbVar.P0.e(true, bjbVar.B0.i() ? bjbVar.B0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    bjbVar.M1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            lfb l2 = lfb.l((ws6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = bjbVar.w0;
                            l2.K0 = bjbVar.x0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (bjbVar.L1 == null) {
                                    bjbVar.L1 = l2;
                                } else {
                                    if (bjbVar.I1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        bjbVar.I1 = arrayList3;
                                        arrayList3.add(bjbVar.L1);
                                    }
                                    if (bjbVar.I1.size() < 10) {
                                        bjbVar.I1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (bjbVar.B0.l(l2)) {
                                bjbVar.L1 = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (bjbVar.I1 != null) {
                        bjbVar.i0(false, true);
                        bjbVar.R0.a(bjbVar.P1);
                        lc9 lc9Var = bjbVar.P0;
                        boolean z6 = bjbVar.P1 == 1;
                        lc9Var.o0 = -1.0f;
                        lc9Var.p0 = z6;
                        lc9Var.invalidate();
                        bjbVar.J1 = new ArrayList();
                        bjbVar.K1 = new ArrayList();
                        for (int i8 = 0; i8 < bjbVar.I1.size(); i8 = tg4.g(i8, i8, 1, bjbVar.K1)) {
                            bjbVar.J1.add(Integer.valueOf(i8));
                        }
                        bjbVar.B0.n(null);
                        bjbVar.J0.a(false, true);
                        bjbVar.m0(true);
                        bjbVar.d(false);
                        bjbVar.J(1, true);
                        xhb xhbVar = bjbVar.e1;
                        if (xhbVar != null) {
                            ob7 ob7Var = xhbVar.h;
                            if (!xhbVar.J && !xhbVar.N && (i3 = kh7.e1().getInt("multistorieshint", 0)) < 3) {
                                kh7.e1().edit().putInt("multistorieshint", i3 + 1).apply();
                                pl.r(ob7Var);
                                xhbVar.J = true;
                                xhbVar.invalidate();
                                pl.f3(ob7Var, 5500L);
                            }
                        }
                        jx4 jx4Var = bjbVar.N0;
                        if (jx4Var != null) {
                            bjbVar.m2 = jx4Var.e.d0();
                            bjbVar.n2 = bjbVar.N0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        lfb lfbVar = bjbVar.L1;
                        if (lfbVar != null) {
                            lfbVar.A();
                        }
                        bjbVar.J0.a(false, true);
                        bjbVar.m0(true);
                        bjbVar.d(false);
                        jx4 jx4Var2 = bjbVar.N0;
                        if (jx4Var2 != null) {
                            bjbVar.m2 = jx4Var2.e.d0();
                            bjbVar.n2 = bjbVar.N0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
