// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wh8 extends d6 {
    public final /* synthetic */ nvb a;
    public final /* synthetic */ PhotoViewer b;

    public wh8(PhotoViewer photoViewer, nvb nvbVar) {
        this.b = photoViewer;
        this.a = nvbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[RETURN] */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        PhotoViewer photoViewer = this.b;
        if (photoViewer.S4 == null && photoViewer.a5 == null) {
            if (photoViewer.Z4 != null) {
                df4.H(photoViewer.U);
                sr5 sr5Var = photoViewer.Z4;
                File L = df4.L(sr5Var == null ? null : sr5Var.f, PhotoViewer.o0(sr5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(df4.A(4), L.getName());
                df4.H(photoViewer.U);
                sr5 sr5Var2 = photoViewer.Z4;
                File L2 = df4.L(sr5Var2 != null ? sr5Var2.f : null, PhotoViewer.o0(sr5Var2), false, true);
                if (!L.exists() && !file.exists() && !L2.exists()) {
                    return false;
                }
            } else if (photoViewer.j7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x03d5, code lost:
    
        if (iq1.u(r0) != false) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:342:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0221  */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.telegram.ui.LaunchActivity] */
    /* JADX WARN: Type inference failed for: r0v173 */
    /* JADX WARN: Type inference failed for: r0v174 */
    /* JADX WARN: Type inference failed for: r0v182 */
    /* JADX WARN: Type inference failed for: r0v236 */
    /* JADX WARN: Type inference failed for: r0v237 */
    /* JADX WARN: Type inference failed for: r0v239 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r2v178 */
    /* JADX WARN: Type inference failed for: r2v179 */
    /* JADX WARN: Type inference failed for: r2v185 */
    /* JADX WARN: Type inference failed for: r2v69, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v99, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v40, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v47 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        k97 k97Var;
        TLObject tLObject;
        sr5 sr5Var;
        TLRPC.Photo photo;
        String str;
        ts1 ts1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        sr5 sr5Var2;
        k97 k97Var2;
        k97 k97Var3;
        int i2;
        td tdVar;
        TextView textView;
        long A0;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i3;
        wj8 wj8Var;
        boolean z2;
        ArrayList arrayList;
        f97 T6;
        ?? r0;
        k97 k97Var4;
        TLRPC.Message message;
        String str2;
        String str3;
        f97 f97Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            zi8 zi8Var = this.b.M1;
            if (zi8Var == null || !zi8Var.j0()) {
                boolean K0 = this.b.K0();
                PhotoViewer photoViewer = this.b;
                if (K0) {
                    photoViewer.y(false);
                    return;
                } else {
                    photoViewer.B(true, false);
                    return;
                }
            }
            return;
        }
        byte b = 0;
        File file2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.j7 != null && !photoViewer2.l2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || j21.b) && photoViewer2.E.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.E.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            gw1 gw1Var = photoViewer3.k4;
            if (gw1Var != null) {
                str3 = "ThisPhoto";
                f97Var = gw1Var.T6(photoViewer3.S4.d1());
            } else {
                str3 = "ThisPhoto";
                f97Var = null;
            }
            if (f97Var != null) {
                arrayList2.addAll(f97Var.d);
            } else {
                arrayList2.add(this.b.S4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    k97 k97Var5 = (k97) arrayList2.get(i4);
                    if (k97Var5.E3()) {
                        z6 = true;
                    } else if (k97Var5.H4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                alertDialog$Builder.k(fg6.M0(2131745614, "SaveGroupMedia"));
                alertDialog$Builder.f(fg6.M0(2131745613, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.J = svb.eh;
                k97 k97Var6 = this.b.S4;
                String M02 = (k97Var6 == null || !k97Var6.H4() || this.b.S4.E3()) ? fg6.M0(2131743736, str3) : fg6.M0(2131743737, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M02, new td(this) { // from class: oh8
                    public final /* synthetic */ wh8 b;

                    {
                        this.b = this;
                    }

                    @Override // td
                    public final void r(wd wdVar, int i5) {
                        File O;
                        byte b3 = b2;
                        wh8 wh8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = wh8Var.b;
                                arrayList3.add(photoViewer4.S4);
                                photoViewer4.j2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = wh8Var.b;
                                k97 k97Var7 = photoViewer5.S4;
                                if (k97Var7 != null) {
                                    File file3 = null;
                                    if ((k97.o1(k97Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && k97.o1(photoViewer5.S4.k).webpage != null && k97.o1(photoViewer5.S4.k).webpage.document == null) {
                                        TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                                        df4.H(photoViewer5.U);
                                        O = df4.L(n0, null, true, true);
                                    } else {
                                        df4.H(photoViewer5.U);
                                        O = df4.O(photoViewer5.S4.k, false, true);
                                    }
                                    boolean L4 = k97.L4(photoViewer5.S4.k);
                                    boolean E3 = photoViewer5.S4.E3();
                                    if (E3) {
                                        TLRPC.Document document = k97.o1(photoViewer5.S4.k) != null ? k97.o1(photoViewer5.S4.k).document : null;
                                        if (document != null) {
                                            df4.H(photoViewer5.U);
                                            File L = df4.L(document, null, false, true);
                                            if (L == null || !L.exists()) {
                                                df4.H(photoViewer5.U);
                                                file3 = df4.L(document, null, true, true);
                                            } else {
                                                file3 = L;
                                            }
                                        }
                                    }
                                    if (!E3) {
                                        if (O != null && O.exists()) {
                                            MediaController.g0(O.toString(), photoViewer5.E, L4 ? 1 : 0, null, null, new rh8(wh8Var, L4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.d2();
                                            break;
                                        }
                                    } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                        MediaController.f0(O.toString(), file3.toString(), photoViewer5.E, new nh8(wh8Var, (byte) 1));
                                        break;
                                    } else {
                                        photoViewer5.d2();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                String G = (z4 || z6) ? fg6.G(arrayList2.size(), "AllNMedia", new Object[0]) : fg6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new td() { // from class: th8
                    /* JADX WARN: Type inference failed for: r1v0, types: [ph8] */
                    @Override // td
                    public final void r(wd wdVar, int i5) {
                        File O;
                        final wh8 wh8Var = wh8.this;
                        PhotoViewer photoViewer4 = wh8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: ph8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i6 = iArr3[0] + 1;
                                iArr3[0] = i6;
                                int i7 = iArr[0];
                                if (i6 == i7) {
                                    sj8 sj8Var = wh8.this.b.f0;
                                    boolean z13 = z10;
                                    int i8 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new h41(sj8Var, null).m(i8 + (z14 ? 1 : 0) > 1 ? g41.w : z14 ? i7 > 1 ? g41.s : g41.r : z13 ? i7 > 1 ? g41.n : g41.h : i7 > 1 ? g41.f : g41.e, i7, -115203550, -1, null).j();
                                }
                            }
                        };
                        final byte b4 = 0;
                        int i6 = 0;
                        while (true) {
                            ArrayList arrayList3 = arrayList2;
                            if (i6 >= arrayList3.size()) {
                                return;
                            }
                            k97 k97Var7 = (k97) arrayList3.get(i6);
                            if (k97Var7 != null) {
                                File file3 = null;
                                if ((k97.o1(k97Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && k97.o1(k97Var7.k).webpage != null && k97.o1(k97Var7.k).webpage.document == null) {
                                    df4.H(photoViewer4.U);
                                    O = df4.L(photoViewer4.n0(photoViewer4.O4, null), null, true, true);
                                } else {
                                    df4.H(photoViewer4.U);
                                    O = df4.O(k97Var7.k, false, true);
                                }
                                boolean L4 = k97.L4(k97Var7.k);
                                boolean E3 = k97Var7.E3();
                                if (E3) {
                                    TLRPC.Document document = k97.o1(k97Var7.k) != null ? k97.o1(k97Var7.k).document : null;
                                    if (document != null) {
                                        df4.H(photoViewer4.U);
                                        File L = df4.L(document, null, false, true);
                                        if (L == null || !L.exists()) {
                                            df4.H(photoViewer4.U);
                                            file3 = df4.L(document, null, true, true);
                                        } else {
                                            file3 = L;
                                        }
                                    }
                                }
                                if (E3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.g0(O.toString(), photoViewer4.E, 0, null, null, new mkc() { // from class: qh8
                                            @Override // mkc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                ph8 ph8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        ul.e3(ph8Var);
                                                        break;
                                                    case 1:
                                                        ul.e3(ph8Var);
                                                        break;
                                                    default:
                                                        ul.e3(ph8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.f0(O.toString(), file3.toString(), photoViewer4.E, new mkc() { // from class: qh8
                                            @Override // mkc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                ph8 ph8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        ul.e3(ph8Var);
                                                        break;
                                                    case 1:
                                                        ul.e3(ph8Var);
                                                        break;
                                                    default:
                                                        ul.e3(ph8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!E3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.g0(O.toString(), photoViewer4.E, L4 ? 1 : 0, null, null, new mkc() { // from class: qh8
                                        @Override // mkc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            ph8 ph8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    ul.e3(ph8Var);
                                                    break;
                                                case 1:
                                                    ul.e3(ph8Var);
                                                    break;
                                                default:
                                                    ul.e3(ph8Var);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            i6++;
                        }
                    }
                });
                alertDialog$Builder.h(fg6.M0(2131752563, "Cancel"), new hb8((byte) 5));
                wd wdVar = alertDialog$Builder.a;
                wdVar.m(this.b.y0(svb.jh));
                wdVar.show();
                View f = wdVar.f(-3);
                if (f instanceof TextView) {
                    int i5 = svb.q7;
                    qwb.X((TextView) f, i5, this.b.w2);
                    f.setBackground(svb.I0(ul.M(3.0f), this.b.y0(i5)));
                    ViewGroup viewGroup = wdVar.u0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        f.bringToFront();
                    }
                }
                wdVar.r(this.b.y0(svb.Wg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            k97 k97Var7 = photoViewer4.S4;
            if (k97Var7 == null) {
                sr5 sr5Var3 = photoViewer4.Z4;
                if (sr5Var3 != null) {
                    String o0 = PhotoViewer.o0(sr5Var3);
                    df4.H(this.b.U);
                    PhotoViewer photoViewer5 = this.b;
                    sr5 sr5Var4 = photoViewer5.Z4;
                    File L = df4.L(sr5Var4 == null ? null : sr5Var4.f, o0, photoViewer5.y5 != 0 || photoViewer5.A5, true);
                    if (L != null && !L.exists()) {
                        df4.H(this.b.U);
                        sr5 sr5Var5 = this.b.Z4;
                        L = df4.L(sr5Var5 == null ? null : sr5Var5.f, o0, false, true);
                    }
                    if (o0 != null) {
                        o0 = o0.toLowerCase();
                    }
                    r13 = o0 != null && (o0.equals("webm") || o0.equals("mp4") || o0.equals("gif"));
                    file = L;
                } else {
                    tj8 tj8Var = photoViewer4.j7;
                    if (tj8Var != null) {
                        file = tj8Var.b(photoViewer4.O4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.j7.a(photoViewer6.O4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(df4.A(4), file.getName());
                }
                k97 k97Var8 = this.b.S4;
                r2 = k97Var8 == null && k97Var8.E3();
                if (r2 != false) {
                    TLRPC.Document document = k97.o1(this.b.S4.k) != null ? k97.o1(this.b.S4.k).document : null;
                    if (document != null) {
                        df4.H(this.b.U);
                        file2 = df4.M(document, false);
                        if (file2 == null || !file2.exists()) {
                            df4.H(this.b.U);
                            file2 = df4.M(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.g0(file.toString(), this.b.E, r13, null, null, new rh8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.f0(file.toString(), file2.toString(), this.b.E, new nh8(this, b));
                    return;
                }
            }
            if ((k97.o1(k97Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && k97.o1(this.b.S4.k).webpage != null && k97.o1(this.b.S4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject n0 = photoViewer7.n0(photoViewer7.O4, null);
                df4.H(this.b.U);
                file = df4.M(n0, true);
                if (!file.exists()) {
                    file = new File(df4.A(4), file.getName());
                }
            } else {
                df4.H(this.b.U);
                file = df4.N(this.b.S4.k);
            }
            a = this.b.S4.H4();
            r13 = a;
            if (file != null) {
                file = new File(df4.A(4), file.getName());
            }
            k97 k97Var82 = this.b.S4;
            if (k97Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                fj2 x = fj2.x();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                x.L(photoViewer8.k0());
                this.b.H0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.D5 != 0) {
                    photoViewer9.r4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.D5);
                    vq6 vq6Var = new vq6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    gw1 gw1Var2 = photoViewer10.k4;
                    if (gw1Var2 != null) {
                        vq6Var.c = gw1Var2.s8;
                    }
                    photoViewer10.B(false, false);
                    Activity activity = this.b.E;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).u0(vq6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21) {
                if (this.b.S4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.D5;
                    k97 k97Var9 = photoViewer11.S4;
                    if (k97Var9 != null) {
                        j = k97Var9.A0();
                    }
                    if (ai3.B(j)) {
                        bundle2.putInt("enc_id", ai3.h(j));
                    } else if (ai3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat M03 = qh7.s1(this.b.U).M0(Long.valueOf(-j));
                        if (M03 != null && M03.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -M03.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.S4.f1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.S4.f1());
                    }
                    yt7.f(this.b.U).k(yt7.s, new Object[0]);
                    Activity activity2 = this.b.E;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.R() > 1 || ul.Q1();
                        gw1 gw1Var3 = new gw1(bundle2);
                        wj8 wj8Var2 = this.b.d;
                        if (wj8Var2 != null) {
                            wj8Var2.Y(gw1Var3);
                        }
                        r02.u0(gw1Var3, z10, true);
                    }
                    this.b.B(false, false);
                    PhotoViewer photoViewer12 = this.b;
                    photoViewer12.S4 = null;
                    VideoAds videoAds = photoViewer12.T4;
                    if (videoAds != null) {
                        videoAds.stop();
                        this.b.T4 = null;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 25) {
                PhotoViewer photoViewer13 = this.b;
                if (photoViewer13.l4 == null || photoViewer13.d == null || (k97Var4 = photoViewer13.S4) == null || (message = k97Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str2 = this.b.S4.k.attachPath;
                    if (!TextUtils.isEmpty(str2)) {
                    }
                }
                str2 = null;
                if (TextUtils.isEmpty(str2)) {
                    df4.H(this.b.U);
                    File P = df4.P(this.b.S4.k);
                    if (P != null && P.exists()) {
                        str2 = P.getAbsolutePath();
                    }
                }
                String str4 = str2;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                gw1 gw1Var4 = this.b.k4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new ct6(0, str4, 0, false, 0, 0));
                this.b.o1(arrayList3, 0, 11, false, new uh8(), gw1Var4);
                this.b.V(null, null, false, null);
                this.b.u1();
                ty2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                k97 k97Var10 = photoViewer14.S4;
                if (k97Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                    return;
                }
                if (!k97Var10.r1) {
                    long A02 = k97Var10.A0();
                    if (ai3.y(A02)) {
                        z2 = se2.V(qh7.s1(this.b.U).M0(Long.valueOf(-A02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.E).N0(photoViewer15.S4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        gw1 gw1Var5 = photoViewer16.k4;
                        T6 = gw1Var5 == null ? gw1Var5.T6(photoViewer16.S4.d1()) : null;
                        if (T6 == null) {
                            arrayList.addAll(T6.d);
                        } else {
                            arrayList.add(this.b.S4);
                        }
                        if (!z2 && arrayList.size() <= 1) {
                            this.b.j2(arrayList);
                            return;
                        }
                        if (arrayList.size() > 1) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putBoolean("onlySelect", true);
                            bundle3.putBoolean("canSelectTopics", true);
                            bundle3.putInt("dialogsType", 3);
                            xl3 xl3Var = new xl3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.S4);
                            PhotoViewer photoViewer17 = this.b;
                            xl3Var.E2 = new db8(this, arrayList4, photoViewer17.k4, (byte) 2);
                            ((LaunchActivity) photoViewer17.E).u0(xl3Var, false, true);
                            this.b.B(false, false);
                            return;
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            if (!((k97) arrayList.get(i6)).R3() || ((k97) arrayList.get(i6)).H4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                        alertDialog$Builder2.k(fg6.M0(2131750538, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(fg6.M0(2131750537, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.J = svb.eh;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? fg6.M0(2131743736, "ThisPhoto") : fg6.M0(2131743737, "ThisMedia"), new td(this) { // from class: oh8
                            public final /* synthetic */ wh8 b;

                            {
                                this.b = this;
                            }

                            @Override // td
                            public final void r(wd wdVar2, int i52) {
                                File O;
                                byte b32 = b3;
                                wh8 wh8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = wh8Var.b;
                                        arrayList32.add(photoViewer42.S4);
                                        photoViewer42.j2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = wh8Var.b;
                                        k97 k97Var72 = photoViewer52.S4;
                                        if (k97Var72 != null) {
                                            File file3 = null;
                                            if ((k97.o1(k97Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && k97.o1(photoViewer52.S4.k).webpage != null && k97.o1(photoViewer52.S4.k).webpage.document == null) {
                                                TLObject n02 = photoViewer52.n0(photoViewer52.O4, null);
                                                df4.H(photoViewer52.U);
                                                O = df4.L(n02, null, true, true);
                                            } else {
                                                df4.H(photoViewer52.U);
                                                O = df4.O(photoViewer52.S4.k, false, true);
                                            }
                                            boolean L4 = k97.L4(photoViewer52.S4.k);
                                            boolean E3 = photoViewer52.S4.E3();
                                            if (E3) {
                                                TLRPC.Document document2 = k97.o1(photoViewer52.S4.k) != null ? k97.o1(photoViewer52.S4.k).document : null;
                                                if (document2 != null) {
                                                    df4.H(photoViewer52.U);
                                                    File L2 = df4.L(document2, null, false, true);
                                                    if (L2 == null || !L2.exists()) {
                                                        df4.H(photoViewer52.U);
                                                        file3 = df4.L(document2, null, true, true);
                                                    } else {
                                                        file3 = L2;
                                                    }
                                                }
                                            }
                                            if (!E3) {
                                                if (O != null && O.exists()) {
                                                    MediaController.g0(O.toString(), photoViewer52.E, L4 ? 1 : 0, null, null, new rh8(wh8Var, L4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.d2();
                                                    break;
                                                }
                                            } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                                MediaController.f0(O.toString(), file3.toString(), photoViewer52.E, new nh8(wh8Var, (byte) 1));
                                                break;
                                            } else {
                                                photoViewer52.d2();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder2.j(r0 != false ? fg6.G(arrayList.size(), "AllNPhotos", new Object[0]) : fg6.G(arrayList.size(), "AllNMedia", new Object[0]), new bf8(this, arrayList, (byte) 4));
                        alertDialog$Builder2.h(fg6.M0(2131752563, "Cancel"), new hb8((byte) 6));
                        wd wdVar2 = alertDialog$Builder2.a;
                        wdVar2.m(this.b.y0(svb.jh));
                        wdVar2.show();
                        View f2 = wdVar2.f(-3);
                        if (f2 instanceof TextView) {
                            int i7 = svb.q7;
                            qwb.X((TextView) f2, i7, this.b.w2);
                            f2.setBackground(svb.I0(ul.M(3.0f), this.b.y0(i7)));
                            ViewGroup viewGroup2 = wdVar2.u0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                f2.bringToFront();
                            }
                        }
                        wdVar2.r(this.b.y0(svb.Wg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.E).N0(photoViewer152.S4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                gw1 gw1Var52 = photoViewer162.k4;
                if (gw1Var52 == null) {
                }
                if (T6 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.e9;
                    photoViewer18.i1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.E == null || (wj8Var = photoViewer19.d) == null) {
                        return;
                    }
                    wj8Var.I();
                    this.b.B(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer20.e1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.s4) {
                                q11.u(photoViewer21.E, k97.o1(photoViewer21.S4.k).webpage.url);
                                this.b.B(false, false);
                                return;
                            }
                            k97 k97Var11 = photoViewer21.S4;
                            if (k97Var11 == null) {
                                tj8 tj8Var2 = photoViewer21.j7;
                                if (tj8Var2 != null) {
                                    boolean v2 = ul.v2(tj8Var2.d(photoViewer21.O4), this.b.E);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (v2) {
                                        photoViewer22.B(false, false);
                                        return;
                                    } else {
                                        photoViewer22.d2();
                                        return;
                                    }
                                }
                                return;
                            }
                            Activity activity3 = photoViewer21.E;
                            nvb nvbVar = this.a;
                            if (!k97Var11.H4() && !this.b.S4.R3() && !this.b.S4.t4()) {
                                z3 = false;
                            }
                            boolean t2 = ul.t2(k97Var11, activity3, nvbVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (t2) {
                                photoViewer23.B(false, false);
                                return;
                            } else {
                                photoViewer23.d2();
                                return;
                            }
                        } catch (Exception e) {
                            if4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.E == null || (k97Var = photoViewer24.S4) == null) {
                            return;
                        }
                        boolean z11 = k97.o1(k97Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        k97 k97Var12 = this.b.S4;
                        if (z11) {
                            tLObject = k97.o1(k97Var12.k).photo;
                        } else if (!(k97.o1(k97Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = k97.o1(this.b.S4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.U3 = new vh8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
                        this.b.U3.show();
                        return;
                    }
                    if (i == 6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b.p0.b;
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(6)) == null || findViewWithTag.getVisibility() != 0) {
                            return;
                        }
                        PhotoViewer photoViewer27 = this.b;
                        if (!photoViewer27.s4) {
                            photoViewer27.r2();
                            return;
                        }
                        if (photoViewer27.g0.d()) {
                            if (PhotoViewer.l9 != null) {
                                PhotoViewer.l9.M();
                            }
                            this.b.J3 = true;
                            PhotoViewer.l9 = PhotoViewer.k9;
                            PhotoViewer.k9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            xj8 xj8Var = photoViewer28.c5;
                            if (xj8Var != null) {
                                ImageReceiver imageReceiver = xj8Var.a;
                                if (!imageReceiver.R0) {
                                    imageReceiver.v0(true, true);
                                }
                            }
                            PhotoViewer photoViewer29 = this.b;
                            photoViewer29.l6 = 1.0f;
                            photoViewer29.f0.invalidate();
                            this.b.P();
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.S4 != null) {
                            df4.H(photoViewer30.U).d(this.b.S4.F0());
                            this.b.w1(false);
                            this.b.j0.setTag(r2);
                            this.b.j0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        k97 k97Var13 = photoViewer31.S4;
                        if (k97Var13 != null) {
                            TLRPC.Document F0 = k97Var13.F0();
                            PhotoViewer photoViewer32 = this.b;
                            gw1 gw1Var6 = photoViewer32.k4;
                            if (gw1Var6 == null || (ts1Var = gw1Var6.a0) == null) {
                                yw6.d0(photoViewer32.U).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ts1Var.i(F0);
                            }
                            qh7.s1(this.b.U).F4(this.b.S4, F0);
                        } else {
                            tj8 tj8Var3 = photoViewer31.j7;
                            if (tj8Var3 == null) {
                                return;
                            }
                            TLObject d = tj8Var3.d(photoViewer31.O4);
                            if (d instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d;
                                yw6.d0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                qh7.s1(this.b.U).F4(this.b.j7.g(), document2);
                            }
                        }
                        sj8 sj8Var = this.b.f0;
                        if (sj8Var != null) {
                            h41.a0(sj8Var, this.a).o(g41.E, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            df4.H(this.b.U);
                            sr5 sr5Var6 = this.b.Z4;
                            File L2 = df4.L(sr5Var6 == null ? null : sr5Var6.f, PhotoViewer.o0(sr5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.Z4.p == 2;
                            if (z12) {
                                df4.H(photoViewer33.U);
                                sr5 sr5Var7 = this.b.Y4;
                                str = df4.L(sr5Var7 == null ? null : sr5Var7.f, PhotoViewer.o0(sr5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(L2.getAbsolutePath(), str, z12);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i8 = photoViewer34.P4;
                            if (i8 < 0 || i8 >= photoViewer34.X6.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            k97 k97Var14 = (k97) photoViewer35.X6.get(photoViewer35.P4);
                            this.b.m5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            ul.f3(new Runnable(this) { // from class: sh8
                                public final /* synthetic */ wh8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    wh8 wh8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            t7 t7Var = wh8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = wh8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = wh8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            qh7.s1(this.b.U).l4.M(k97Var14, new eh8(this.b, (byte) 6));
                            return;
                        }
                        if (i == 20) {
                            this.b.m5 = false;
                            final byte b5 = 2;
                            ul.f3(new Runnable(this) { // from class: sh8
                                public final /* synthetic */ wh8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    wh8 wh8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            t7 t7Var = wh8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = wh8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = wh8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            return;
                        }
                        if (i == 126) {
                            jnc jncVar = this.b.l7;
                            if (jncVar != null) {
                                jncVar.d();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                sr5 sr5Var8 = photoViewer36.Y4;
                                TLRPC.Photo photo2 = ((sr5Var8 == null || (photo = sr5Var8.l) == null) && ((sr5Var = photoViewer36.Z4) == null || (photo = sr5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    xj.G(photoViewer36.U, photoViewer36.y5, new b83(), photoViewer36.E, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.Z2;
                        photoViewer37.Z2 = z13;
                        inc.m0(photoViewer37.S4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        inc incVar = photoViewer38.G2;
                        if (incVar != null) {
                            incVar.r0(photoViewer38.Z2);
                        }
                        PhotoViewer photoViewer39 = this.b;
                        photoViewer39.t0.g(photoViewer39.Z2);
                        PhotoViewer photoViewer40 = this.b;
                        photoViewer40.t0.setSelectorColor(photoViewer40.Z2 ? 259241196 : 268435455);
                        return;
                    }
                    PhotoViewer photoViewer41 = this.b;
                    TLRPC.Photo photo3 = (TLRPC.Photo) photoViewer41.e7.get(photoViewer41.O4);
                    if (photo3 == null || photo3.sizes.isEmpty()) {
                        return;
                    }
                    TLRPC.PhotoSize v = df4.v(800, photo3.sizes);
                    TLRPC.PhotoSize v3 = df4.v(90, photo3.sizes);
                    uic h = uic.h(this.b.U);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.y5 == h.n) {
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.U).sendRequest(tL_photos_updateProfilePhoto, new ua5(this, h, photo3, (byte) 29));
                        TLRPC.User X1 = qh7.s1(this.b.U).X1(Long.valueOf(h.n));
                        if (X1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = v3.location;
                            userProfilePhoto.photo_big = v.location;
                            h.v(X1);
                            h.u(true);
                            yt7.f(this.b.U).k(yt7.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat M04 = qh7.s1(photoViewer42.U).M0(Long.valueOf(-this.b.y5));
                        if (M04 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        qh7.s1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = M04.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = v3.location;
                        chatPhoto.photo_big = v.location;
                        yt7.f(this.b.U).k(2, 2);
                    }
                    this.b.h7 = sr5.i(v, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.e7.remove(photoViewer43.O4);
                    this.b.e7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    sr5 sr5Var9 = (sr5) photoViewer44.Z6.get(photoViewer44.O4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.Z6.remove(photoViewer45.O4);
                    this.b.Z6.add(0, sr5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    sr5 sr5Var10 = (sr5) photoViewer46.a7.get(photoViewer46.O4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.a7.remove(photoViewer47.O4);
                    this.b.a7.add(0, sr5Var10);
                    PhotoViewer photoViewer48 = this.b;
                    Long l = (Long) photoViewer48.b7.get(photoViewer48.O4);
                    PhotoViewer photoViewer49 = this.b;
                    photoViewer49.b7.remove(photoViewer49.O4);
                    this.b.b7.add(0, l);
                    PhotoViewer photoViewer50 = this.b;
                    TLRPC.Message message2 = (TLRPC.Message) photoViewer50.c7.get(photoViewer50.O4);
                    PhotoViewer photoViewer51 = this.b;
                    photoViewer51.c7.remove(photoViewer51.O4);
                    this.b.c7.add(0, message2);
                    zg7 U0 = qh7.s1(this.b.U).U0(this.b.y5);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= U0.b.size()) {
                            break;
                        }
                        TLRPC.Photo photo4 = (TLRPC.Photo) U0.b.get(i9);
                        if (photo4 != null && photo4.id == photo3.id) {
                            U0.c(i9);
                            break;
                        }
                        i9++;
                    }
                    PhotoViewer photoViewer52 = this.b;
                    photoViewer52.O4 = -1;
                    photoViewer52.K1(0);
                    fi5 fi5Var = this.b.m1;
                    fi5Var.d.clear();
                    fi5Var.e.clear();
                    fi5Var.c.clear();
                    this.b.m1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                    final byte b6 = 0;
                    ul.f3(new Runnable(this) { // from class: sh8
                        public final /* synthetic */ wh8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b6;
                            wh8 wh8Var = this.b;
                            switch (b52) {
                                case 0:
                                    t7 t7Var = wh8Var.b.p0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = wh8Var.b;
                                    photoViewer362.p0.u(19);
                                    photoViewer362.p0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = wh8Var.b;
                                    photoViewer372.p0.S(19);
                                    photoViewer372.p0.u(20);
                                    break;
                            }
                        }
                    }, 300L);
                    return;
                }
                PhotoViewer photoViewer54 = this.b;
                if (photoViewer54.E == null || photoViewer54.d == null) {
                    return;
                }
                k97 k97Var15 = photoViewer54.S4;
                if (k97Var15 != null && !k97Var15.r1) {
                    long A03 = k97Var15.A0();
                    if (ai3.y(A03)) {
                        z = se2.T(qh7.s1(this.b.U).M0(Long.valueOf(-A03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(fg6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.s4 || (!((sr5Var2 = photoViewer55.Z4) == null || sr5Var2 == photoViewer55.Y4) || ((k97Var2 = photoViewer55.S4) != null && k97Var2.H4()))) {
                                alertDialog$Builder3.k(fg6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(fg6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(fg6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                k97 k97Var16 = this.b.S4;
                                if (k97Var16 == null || !k97Var16.r3()) {
                                    alertDialog$Builder3.k(fg6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(fg6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(fg6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(fg6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(fg6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(fg6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        k97Var3 = this.b.S4;
                        if (k97Var3 != null && !k97Var3.r1) {
                            A0 = k97Var3.A0();
                            if (!ai3.B(A0)) {
                                boolean D = ai3.D(A0);
                                int i10 = this.b.U;
                                if (D) {
                                    user = qh7.s1(i10).X1(Long.valueOf(A0));
                                    M0 = null;
                                } else {
                                    M0 = qh7.s1(i10).M0(Long.valueOf(-A0));
                                    user = null;
                                }
                                if (user != null || !se2.T(M0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                    int i11 = this.b.U;
                                    int i12 = user != null ? qh7.s1(i11).W2 : qh7.s1(i11).V2;
                                    if ((user != null && user.id != uic.h(this.b.U).e()) || M0 != null) {
                                        ?? r4 = user != null && qh7.s1(this.b.U).X2;
                                        k97 k97Var17 = this.b.S4;
                                        TLRPC.MessageAction messageAction = k97Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((k97Var17.O3() || r4 != false || se2.N(M0)) && currentTime - this.b.S4.k.date <= i12)) {
                                            ?? frameLayout = new FrameLayout(this.b.E);
                                            TLRPC.Chat chat = M0;
                                            ni2 ni2Var = new ni2(1, this.a, this.b.E);
                                            ni2Var.setBackgroundDrawable(svb.M0(false));
                                            if (chat != null) {
                                                i3 = 0;
                                                tdVar = null;
                                                ni2Var.e(fg6.M0(2131751498, "DeleteForAll"), "", false, false, false);
                                                i2 = 2131752563;
                                            } else {
                                                i3 = 0;
                                                tdVar = null;
                                                Object[] objArr = {ijc.j(user)};
                                                i2 = 2131752563;
                                                ni2Var.e(fg6.Y(2131751497, "DeleteForUser", objArr), "", false, false, false);
                                            }
                                            ni2Var.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), i3, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), i3);
                                            frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ni2Var.setOnClickListener(new re(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.H = (byte) 9;
                                            alertDialog$Builder3.j(fg6.M0(2131751556, "Delete"), new bf8(this, zArr, (byte) 5));
                                            alertDialog$Builder3.g(fg6.M0(i2, "Cancel"), tdVar);
                                            wd wdVar3 = alertDialog$Builder3.a;
                                            this.b.b2(alertDialog$Builder3);
                                            textView = (TextView) wdVar3.f(-1);
                                            if (textView == null) {
                                                qwb.X(textView, svb.q7, this.b.w2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    i2 = 2131752563;
                                    tdVar = null;
                                    alertDialog$Builder3.j(fg6.M0(2131751556, "Delete"), new bf8(this, zArr, (byte) 5));
                                    alertDialog$Builder3.g(fg6.M0(i2, "Cancel"), tdVar);
                                    wd wdVar32 = alertDialog$Builder3.a;
                                    this.b.b2(alertDialog$Builder3);
                                    textView = (TextView) wdVar32.f(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752563;
                        tdVar = null;
                        alertDialog$Builder3.j(fg6.M0(2131751556, "Delete"), new bf8(this, zArr, (byte) 5));
                        alertDialog$Builder3.g(fg6.M0(i2, "Cancel"), tdVar);
                        wd wdVar322 = alertDialog$Builder3.a;
                        this.b.b2(alertDialog$Builder3);
                        textView = (TextView) wdVar322.f(-1);
                        if (textView == null) {
                        }
                    }
                }
                z = false;
                ?? alertDialog$Builder32 = new AlertDialog$Builder(this.b.E);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                k97Var3 = this.b.S4;
                if (k97Var3 != null) {
                    A0 = k97Var3.A0();
                    if (!ai3.B(A0)) {
                    }
                }
                i2 = 2131752563;
                tdVar = null;
                alertDialog$Builder32.j(fg6.M0(2131751556, "Delete"), new bf8(this, zArr2, (byte) 5));
                alertDialog$Builder32.g(fg6.M0(i2, "Cancel"), tdVar);
                wd wdVar3222 = alertDialog$Builder32.a;
                this.b.b2(alertDialog$Builder32);
                textView = (TextView) wdVar3222.f(-1);
                if (textView == null) {
                }
            }
        }
    }
}
