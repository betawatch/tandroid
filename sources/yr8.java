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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yr8 extends d6 {
    public final /* synthetic */ krd a;
    public final /* synthetic */ PhotoViewer b;

    public yr8(PhotoViewer photoViewer, krd krdVar) {
        this.b = photoViewer;
        this.a = krdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[RETURN] */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        PhotoViewer photoViewer = this.b;
        if (photoViewer.V4 == null && photoViewer.d5 == null) {
            if (photoViewer.c5 != null) {
                hk4.I(photoViewer.X);
                oz5 oz5Var = photoViewer.c5;
                File M = hk4.M(oz5Var == null ? null : oz5Var.f, PhotoViewer.p0(oz5Var), photoViewer.B5 != 0 || photoViewer.D5, true);
                File file = new File(hk4.B(4), M.getName());
                hk4.I(photoViewer.X);
                oz5 oz5Var2 = photoViewer.c5;
                File M2 = hk4.M(oz5Var2 != null ? oz5Var2.f : null, PhotoViewer.p0(oz5Var2), false, true);
                if (!M.exists() && !file.exists() && !M2.exists()) {
                    return false;
                }
            } else if (photoViewer.m7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03da, code lost:
    
        if (xr1.t(r0) != false) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0661  */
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
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r2v181 */
    /* JADX WARN: Type inference failed for: r2v182 */
    /* JADX WARN: Type inference failed for: r2v188 */
    /* JADX WARN: Type inference failed for: r2v71, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v115, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v66, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v73 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        vh7 vh7Var;
        TLObject tLObject;
        oz5 oz5Var;
        TLRPC.Photo photo;
        String str;
        eu1 eu1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        oz5 oz5Var2;
        vh7 vh7Var2;
        vh7 vh7Var3;
        int i2;
        String str2;
        ve veVar;
        TextView textView;
        long D0;
        TLRPC.Chat O0;
        TLRPC.User user;
        yt8 yt8Var;
        boolean z2;
        ArrayList arrayList;
        qh7 d7;
        ?? r0;
        vh7 vh7Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        qh7 qh7Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            bt8 bt8Var = this.b.P1;
            if (bt8Var == null || !bt8Var.k0()) {
                boolean L0 = this.b.L0();
                PhotoViewer photoViewer = this.b;
                if (L0) {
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
        r9 = null;
        File file2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.m7 != null && !photoViewer2.o2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || a41.b) && photoViewer2.H.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.H.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            rx1 rx1Var = photoViewer3.n4;
            if (rx1Var != null) {
                str4 = "ThisPhoto";
                qh7Var = rx1Var.d7(photoViewer3.V4.g1());
            } else {
                str4 = "ThisPhoto";
                qh7Var = null;
            }
            if (qh7Var != null) {
                arrayList2.addAll(qh7Var.d);
            } else {
                arrayList2.add(this.b.V4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    vh7 vh7Var5 = (vh7) arrayList2.get(i3);
                    if (vh7Var5.P3()) {
                        z6 = true;
                    } else if (vh7Var5.T4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.H, this.a);
                alertDialog$Builder.k(qo6.M0(2131745503, "SaveGroupMedia"));
                alertDialog$Builder.f(qo6.M0(2131745502, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.M = ord.Yg;
                vh7 vh7Var6 = this.b.V4;
                String M0 = (vh7Var6 == null || !vh7Var6.T4() || this.b.V4.P3()) ? qo6.M0(2131743590, str4) : qo6.M0(2131743591, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M0, new ve(this) { // from class: qr8
                    public final /* synthetic */ yr8 b;

                    {
                        this.b = this;
                    }

                    @Override // ve
                    public final void o(df dfVar, int i4) {
                        File P;
                        byte b3 = b2;
                        yr8 yr8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = yr8Var.b;
                                arrayList3.add(photoViewer4.V4);
                                photoViewer4.k2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = yr8Var.b;
                                vh7 vh7Var7 = photoViewer5.V4;
                                if (vh7Var7 != null) {
                                    File file3 = null;
                                    if ((vh7.r1(vh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && vh7.r1(photoViewer5.V4.k).webpage != null && vh7.r1(photoViewer5.V4.k).webpage.document == null) {
                                        TLObject o0 = photoViewer5.o0(photoViewer5.R4, null);
                                        hk4.I(photoViewer5.X);
                                        P = hk4.M(o0, null, true, true);
                                    } else {
                                        hk4.I(photoViewer5.X);
                                        P = hk4.P(photoViewer5.V4.k, false, true);
                                    }
                                    boolean X4 = vh7.X4(photoViewer5.V4.k);
                                    boolean P3 = photoViewer5.V4.P3();
                                    if (P3) {
                                        TLRPC.Document document = vh7.r1(photoViewer5.V4.k) != null ? vh7.r1(photoViewer5.V4.k).document : null;
                                        if (document != null) {
                                            hk4.I(photoViewer5.X);
                                            File M = hk4.M(document, null, false, true);
                                            if (M == null || !M.exists()) {
                                                hk4.I(photoViewer5.X);
                                                file3 = hk4.M(document, null, true, true);
                                            } else {
                                                file3 = M;
                                            }
                                        }
                                    }
                                    if (!P3) {
                                        if (P != null && P.exists()) {
                                            MediaController.b0(P.toString(), photoViewer5.H, X4 ? 1 : 0, null, null, new tr8(yr8Var, X4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.e2();
                                            break;
                                        }
                                    } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer5.H, new pr8(yr8Var, (byte) 1));
                                        break;
                                    } else {
                                        photoViewer5.e2();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                String G = (z4 || z6) ? qo6.G(arrayList2.size(), "AllNMedia", new Object[0]) : qo6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new ve() { // from class: vr8
                    /* JADX WARN: Type inference failed for: r1v0, types: [rr8] */
                    @Override // ve
                    public final void o(df dfVar, int i4) {
                        File P;
                        final yr8 yr8Var = yr8.this;
                        PhotoViewer photoViewer4 = yr8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: rr8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i5 = iArr3[0] + 1;
                                iArr3[0] = i5;
                                int i6 = iArr[0];
                                if (i5 == i6) {
                                    ut8 ut8Var = yr8.this.b.i0;
                                    boolean z13 = z10;
                                    int i7 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new x51(ut8Var, null).m(i7 + (z14 ? 1 : 0) > 1 ? w51.w : z14 ? i6 > 1 ? w51.s : w51.r : z13 ? i6 > 1 ? w51.n : w51.h : i6 > 1 ? w51.f : w51.e, i6, -115203550, -1, null).j();
                                }
                            }
                        };
                        final byte b4 = 0;
                        int i5 = 0;
                        while (true) {
                            ArrayList arrayList3 = arrayList2;
                            if (i5 >= arrayList3.size()) {
                                return;
                            }
                            vh7 vh7Var7 = (vh7) arrayList3.get(i5);
                            if (vh7Var7 != null) {
                                File file3 = null;
                                if ((vh7.r1(vh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && vh7.r1(vh7Var7.k).webpage != null && vh7.r1(vh7Var7.k).webpage.document == null) {
                                    hk4.I(photoViewer4.X);
                                    P = hk4.M(photoViewer4.o0(photoViewer4.R4, null), null, true, true);
                                } else {
                                    hk4.I(photoViewer4.X);
                                    P = hk4.P(vh7Var7.k, false, true);
                                }
                                boolean X4 = vh7.X4(vh7Var7.k);
                                boolean P3 = vh7Var7.P3();
                                if (P3) {
                                    TLRPC.Document document = vh7.r1(vh7Var7.k) != null ? vh7.r1(vh7Var7.k).document : null;
                                    if (document != null) {
                                        hk4.I(photoViewer4.X);
                                        File M = hk4.M(document, null, false, true);
                                        if (M == null || !M.exists()) {
                                            hk4.I(photoViewer4.X);
                                            file3 = hk4.M(document, null, true, true);
                                        } else {
                                            file3 = M;
                                        }
                                    }
                                }
                                if (P3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(P.toString(), photoViewer4.H, 0, null, null, new qhe() { // from class: sr8
                                            @Override // qhe
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                rr8 rr8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        an.h3(rr8Var);
                                                        break;
                                                    case 1:
                                                        an.h3(rr8Var);
                                                        break;
                                                    default:
                                                        an.h3(rr8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer4.H, new qhe() { // from class: sr8
                                            @Override // qhe
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                rr8 rr8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        an.h3(rr8Var);
                                                        break;
                                                    case 1:
                                                        an.h3(rr8Var);
                                                        break;
                                                    default:
                                                        an.h3(rr8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!P3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(P.toString(), photoViewer4.H, X4 ? 1 : 0, null, null, new qhe() { // from class: sr8
                                        @Override // qhe
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            rr8 rr8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    an.h3(rr8Var);
                                                    break;
                                                case 1:
                                                    an.h3(rr8Var);
                                                    break;
                                                default:
                                                    an.h3(rr8Var);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            i5++;
                        }
                    }
                });
                alertDialog$Builder.h(qo6.M0(2131752532, "Cancel"), new lf8((byte) 11));
                df dfVar = alertDialog$Builder.a;
                dfVar.k(this.b.z0(ord.dh));
                dfVar.show();
                View d = dfVar.d(-3);
                if (d instanceof TextView) {
                    int i4 = ord.k7;
                    qsd.X((TextView) d, i4, this.b.z2);
                    d.setBackground(ord.H0(an.M(3.0f), this.b.z0(i4)));
                    ViewGroup viewGroup = dfVar.x0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                dfVar.p(this.b.z0(ord.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            vh7 vh7Var7 = photoViewer4.V4;
            if (vh7Var7 == null) {
                oz5 oz5Var3 = photoViewer4.c5;
                if (oz5Var3 != null) {
                    String p0 = PhotoViewer.p0(oz5Var3);
                    hk4.I(this.b.X);
                    PhotoViewer photoViewer5 = this.b;
                    oz5 oz5Var4 = photoViewer5.c5;
                    File M = hk4.M(oz5Var4 == null ? null : oz5Var4.f, p0, photoViewer5.B5 != 0 || photoViewer5.D5, true);
                    if (M != null && !M.exists()) {
                        hk4.I(this.b.X);
                        oz5 oz5Var5 = this.b.c5;
                        M = hk4.M(oz5Var5 == null ? null : oz5Var5.f, p0, false, true);
                    }
                    if (p0 != null) {
                        p0 = p0.toLowerCase();
                    }
                    r13 = p0 != null && (p0.equals("webm") || p0.equals("mp4") || p0.equals("gif"));
                    file = M;
                } else {
                    vt8 vt8Var = photoViewer4.m7;
                    if (vt8Var != null) {
                        file = vt8Var.b(photoViewer4.R4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.m7.a(photoViewer6.R4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(hk4.B(4), file.getName());
                }
                vh7 vh7Var8 = this.b.V4;
                r2 = vh7Var8 == null && vh7Var8.P3();
                if (r2 != false) {
                    TLRPC.Document document = vh7.r1(this.b.V4.k) != null ? vh7.r1(this.b.V4.k).document : null;
                    if (document != null) {
                        hk4.I(this.b.X);
                        file2 = hk4.N(document, false);
                        if (file2 == null || !file2.exists()) {
                            hk4.I(this.b.X);
                            file2 = hk4.N(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.e2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.H, r13, null, null, new tr8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.e2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.H, new pr8(this, b));
                    return;
                }
            }
            if ((vh7.r1(vh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && vh7.r1(this.b.V4.k).webpage != null && vh7.r1(this.b.V4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject o0 = photoViewer7.o0(photoViewer7.R4, null);
                hk4.I(this.b.X);
                file = hk4.N(o0, true);
                if (!file.exists()) {
                    file = new File(hk4.B(4), file.getName());
                }
            } else {
                hk4.I(this.b.X);
                file = hk4.O(this.b.V4.k);
            }
            a = this.b.V4.T4();
            r13 = a;
            if (file != null) {
                file = new File(hk4.B(4), file.getName());
            }
            vh7 vh7Var82 = this.b.V4;
            if (vh7Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                sl2 R = sl2.R();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                R.a0(photoViewer8.l0());
                this.b.K0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.G5 != 0) {
                    photoViewer9.u4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.G5);
                    xz6 xz6Var = new xz6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    rx1 rx1Var2 = photoViewer10.n4;
                    if (rx1Var2 != null) {
                        xz6Var.c = rx1Var2.y8;
                    }
                    photoViewer10.B(false, false);
                    Activity activity = this.b.H;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).v0(xz6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21 || i == 127) {
                if (this.b.V4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.G5;
                    vh7 vh7Var9 = photoViewer11.V4;
                    if (vh7Var9 != null) {
                        j = vh7Var9.D0();
                    }
                    if (dm3.B(j)) {
                        bundle2.putInt("enc_id", dm3.h(j));
                    } else if (dm3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat O02 = kq7.w1(this.b.X).O0(Long.valueOf(-j));
                        if (O02 != null && O02.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -O02.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.V4.i1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.V4.i1());
                    }
                    if (i == 127) {
                        bundle2.putInt("edit_message", this.b.V4.i1());
                    }
                    e38.f(this.b.X).k(e38.s, new Object[0]);
                    Activity activity2 = this.b.H;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.S() > 1 || an.S1();
                        rx1 rx1Var3 = new rx1(bundle2);
                        yt8 yt8Var2 = this.b.d;
                        if (yt8Var2 != null) {
                            yt8Var2.Y(rx1Var3);
                        }
                        r02.v0(rx1Var3, z10, true);
                    }
                    this.b.B(false, false);
                    PhotoViewer photoViewer12 = this.b;
                    photoViewer12.V4 = null;
                    VideoAds videoAds = photoViewer12.W4;
                    if (videoAds != null) {
                        videoAds.stop();
                        this.b.W4 = null;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 25) {
                PhotoViewer photoViewer13 = this.b;
                if (photoViewer13.o4 == null || photoViewer13.d == null || (vh7Var4 = photoViewer13.V4) == null || (message = vh7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.V4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    hk4.I(this.b.X);
                    File Q = hk4.Q(this.b.V4.k);
                    if (Q != null && Q.exists()) {
                        str3 = Q.getAbsolutePath();
                    }
                }
                String str5 = str3;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                rx1 rx1Var4 = this.b.n4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new t17(0, str5, 0, false, 0, 0));
                this.b.p1(arrayList3, 0, 11, false, new wr8(), rx1Var4);
                this.b.V(null, null, false, null);
                this.b.v1();
                h13.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                vh7 vh7Var10 = photoViewer14.V4;
                if (vh7Var10 == null || !(photoViewer14.H instanceof LaunchActivity)) {
                    return;
                }
                if (!vh7Var10.r1) {
                    long D02 = vh7Var10.D0();
                    if (dm3.y(D02)) {
                        z2 = yg2.V(kq7.w1(this.b.X).O0(Long.valueOf(-D02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.H).P0(photoViewer15.V4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        rx1 rx1Var5 = photoViewer16.n4;
                        d7 = rx1Var5 != null ? rx1Var5.d7(photoViewer16.V4.g1()) : null;
                        if (d7 == null) {
                            arrayList.addAll(d7.d);
                        } else {
                            arrayList.add(this.b.V4);
                        }
                        if (!z2 && arrayList.size() <= 1) {
                            this.b.k2(arrayList);
                            return;
                        }
                        if (arrayList.size() > 1) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putBoolean("onlySelect", true);
                            bundle3.putBoolean("canSelectTopics", true);
                            bundle3.putInt("dialogsType", 3);
                            zp3 zp3Var = new zp3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.V4);
                            PhotoViewer photoViewer17 = this.b;
                            zp3Var.H2 = new fl8(this, arrayList4, photoViewer17.n4, (byte) 2);
                            ((LaunchActivity) photoViewer17.H).v0(zp3Var, false, true);
                            this.b.B(false, false);
                            return;
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (!((vh7) arrayList.get(i5)).c4() || ((vh7) arrayList.get(i5)).T4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.H, this.a);
                        alertDialog$Builder2.k(qo6.M0(2131750503, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(qo6.M0(2131750502, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.M = ord.Yg;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? qo6.M0(2131743590, "ThisPhoto") : qo6.M0(2131743591, "ThisMedia"), new ve(this) { // from class: qr8
                            public final /* synthetic */ yr8 b;

                            {
                                this.b = this;
                            }

                            @Override // ve
                            public final void o(df dfVar2, int i42) {
                                File P;
                                byte b32 = b3;
                                yr8 yr8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = yr8Var.b;
                                        arrayList32.add(photoViewer42.V4);
                                        photoViewer42.k2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = yr8Var.b;
                                        vh7 vh7Var72 = photoViewer52.V4;
                                        if (vh7Var72 != null) {
                                            File file3 = null;
                                            if ((vh7.r1(vh7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && vh7.r1(photoViewer52.V4.k).webpage != null && vh7.r1(photoViewer52.V4.k).webpage.document == null) {
                                                TLObject o02 = photoViewer52.o0(photoViewer52.R4, null);
                                                hk4.I(photoViewer52.X);
                                                P = hk4.M(o02, null, true, true);
                                            } else {
                                                hk4.I(photoViewer52.X);
                                                P = hk4.P(photoViewer52.V4.k, false, true);
                                            }
                                            boolean X4 = vh7.X4(photoViewer52.V4.k);
                                            boolean P3 = photoViewer52.V4.P3();
                                            if (P3) {
                                                TLRPC.Document document2 = vh7.r1(photoViewer52.V4.k) != null ? vh7.r1(photoViewer52.V4.k).document : null;
                                                if (document2 != null) {
                                                    hk4.I(photoViewer52.X);
                                                    File M2 = hk4.M(document2, null, false, true);
                                                    if (M2 == null || !M2.exists()) {
                                                        hk4.I(photoViewer52.X);
                                                        file3 = hk4.M(document2, null, true, true);
                                                    } else {
                                                        file3 = M2;
                                                    }
                                                }
                                            }
                                            if (!P3) {
                                                if (P != null && P.exists()) {
                                                    MediaController.b0(P.toString(), photoViewer52.H, X4 ? 1 : 0, null, null, new tr8(yr8Var, X4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.e2();
                                                    break;
                                                }
                                            } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(P.toString(), file3.toString(), photoViewer52.H, new pr8(yr8Var, (byte) 1));
                                                break;
                                            } else {
                                                photoViewer52.e2();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder2.j(r0 != false ? qo6.G(arrayList.size(), "AllNPhotos", new Object[0]) : qo6.G(arrayList.size(), "AllNMedia", new Object[0]), new il8(this, arrayList, (byte) 9));
                        alertDialog$Builder2.h(qo6.M0(2131752532, "Cancel"), new lf8((byte) 12));
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.k(this.b.z0(ord.dh));
                        dfVar2.show();
                        View d2 = dfVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i6 = ord.k7;
                            qsd.X((TextView) d2, i6, this.b.z2);
                            d2.setBackground(ord.H0(an.M(3.0f), this.b.z0(i6)));
                            ViewGroup viewGroup2 = dfVar2.x0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        dfVar2.p(this.b.z0(ord.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.H).P0(photoViewer152.V4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                rx1 rx1Var52 = photoViewer162.n4;
                if (rx1Var52 != null) {
                }
                if (d7 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.i9;
                    photoViewer18.j1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.H == null || (yt8Var = photoViewer19.d) == null) {
                        return;
                    }
                    yt8Var.I();
                    this.b.B(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer20.f1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.v4) {
                                g31.u(photoViewer21.H, vh7.r1(photoViewer21.V4.k).webpage.url);
                                this.b.B(false, false);
                                return;
                            }
                            vh7 vh7Var11 = photoViewer21.V4;
                            if (vh7Var11 == null) {
                                vt8 vt8Var2 = photoViewer21.m7;
                                if (vt8Var2 != null) {
                                    boolean x2 = an.x2(vt8Var2.d(photoViewer21.R4), this.b.H);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (x2) {
                                        photoViewer22.B(false, false);
                                        return;
                                    } else {
                                        photoViewer22.e2();
                                        return;
                                    }
                                }
                                return;
                            }
                            Activity activity3 = photoViewer21.H;
                            krd krdVar = this.a;
                            if (!vh7Var11.T4() && !this.b.V4.c4() && !this.b.V4.E4()) {
                                z3 = false;
                            }
                            boolean v2 = an.v2(vh7Var11, activity3, krdVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (v2) {
                                photoViewer23.B(false, false);
                                return;
                            } else {
                                photoViewer23.e2();
                                return;
                            }
                        } catch (Exception e) {
                            mk4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.H == null || (vh7Var = photoViewer24.V4) == null) {
                            return;
                        }
                        boolean z11 = vh7.r1(vh7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        vh7 vh7Var12 = this.b.V4;
                        if (z11) {
                            tLObject = vh7.r1(vh7Var12.k).photo;
                        } else if (!(vh7.r1(vh7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = vh7.r1(this.b.V4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.X3 = new xr8(this, photoViewer26.H, photoViewer26.V4, tLObject2, this.a);
                        this.b.X3.show();
                        return;
                    }
                    byte b4 = 6;
                    if (i == 6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b.s0.b;
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(6)) == null || findViewWithTag.getVisibility() != 0) {
                            return;
                        }
                        PhotoViewer photoViewer27 = this.b;
                        if (!photoViewer27.v4) {
                            photoViewer27.s2();
                            return;
                        }
                        if (photoViewer27.j0.d()) {
                            if (PhotoViewer.p9 != null) {
                                PhotoViewer.p9.L();
                            }
                            this.b.M3 = true;
                            PhotoViewer.p9 = PhotoViewer.o9;
                            PhotoViewer.o9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            zt8 zt8Var = photoViewer28.f5;
                            if (zt8Var != null) {
                                ImageReceiver imageReceiver = zt8Var.a;
                                if (!imageReceiver.U0) {
                                    imageReceiver.u0(true, true);
                                }
                            }
                            PhotoViewer photoViewer29 = this.b;
                            photoViewer29.o6 = 1.0f;
                            photoViewer29.i0.invalidate();
                            this.b.O();
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.V4 != null) {
                            hk4.I(photoViewer30.X).d(this.b.V4.I0());
                            this.b.x1(false);
                            this.b.m0.setTag(r2);
                            this.b.m0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        vh7 vh7Var13 = photoViewer31.V4;
                        if (vh7Var13 != null) {
                            TLRPC.Document I0 = vh7Var13.I0();
                            PhotoViewer photoViewer32 = this.b;
                            rx1 rx1Var6 = photoViewer32.n4;
                            if (rx1Var6 == null || (eu1Var = rx1Var6.e0) == null) {
                                q57.e0(photoViewer32.X).c(I0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                eu1Var.j(I0);
                            }
                            kq7.w1(this.b.X).L4(this.b.V4, I0);
                        } else {
                            vt8 vt8Var3 = photoViewer31.m7;
                            if (vt8Var3 == null) {
                                return;
                            }
                            TLObject d3 = vt8Var3.d(photoViewer31.R4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                q57.e0(this.b.X).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                kq7.w1(this.b.X).L4(this.b.m7.g(), document2);
                            }
                        }
                        ut8 ut8Var = this.b.i0;
                        if (ut8Var != null) {
                            x51.a0(ut8Var, this.a).o(w51.H, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            hk4.I(this.b.X);
                            oz5 oz5Var6 = this.b.c5;
                            File M2 = hk4.M(oz5Var6 == null ? null : oz5Var6.f, PhotoViewer.p0(oz5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.c5.p == 2;
                            if (z12) {
                                hk4.I(photoViewer33.X);
                                oz5 oz5Var7 = this.b.b5;
                                str = hk4.M(oz5Var7 == null ? null : oz5Var7.f, PhotoViewer.p0(oz5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(M2.getAbsolutePath(), str, z12);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i7 = photoViewer34.S4;
                            if (i7 < 0 || i7 >= photoViewer34.a7.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            vh7 vh7Var14 = (vh7) photoViewer35.a7.get(photoViewer35.S4);
                            this.b.p5 = true;
                            final byte b5 = true ? (byte) 1 : (byte) 0;
                            an.i3(new Runnable(this) { // from class: ur8
                                public final /* synthetic */ yr8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    yr8 yr8Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            t7 t7Var = yr8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = yr8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = yr8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            kq7.w1(this.b.X).o4.N(vh7Var14, new gr8(this.b, b4));
                            return;
                        }
                        if (i == 20) {
                            this.b.p5 = false;
                            final byte b6 = 2;
                            an.i3(new Runnable(this) { // from class: ur8
                                public final /* synthetic */ yr8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b6;
                                    yr8 yr8Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            t7 t7Var = yr8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = yr8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = yr8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            return;
                        }
                        if (i == 126) {
                            tle tleVar = this.b.o7;
                            if (tleVar != null) {
                                tleVar.j();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                oz5 oz5Var8 = photoViewer36.b5;
                                TLRPC.Photo photo2 = ((oz5Var8 == null || (photo = oz5Var8.l) == null) && ((oz5Var = photoViewer36.c5) == null || (photo = oz5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    dl.G(photoViewer36.X, photoViewer36.B5, new ua3(), photoViewer36.H, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.c3;
                        photoViewer37.c3 = z13;
                        rle.m0(photoViewer37.V4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        rle rleVar = photoViewer38.J2;
                        if (rleVar != null) {
                            rleVar.r0(photoViewer38.c3);
                        }
                        PhotoViewer photoViewer39 = this.b;
                        photoViewer39.w0.g(photoViewer39.c3);
                        PhotoViewer photoViewer40 = this.b;
                        photoViewer40.w0.setSelectorColor(photoViewer40.c3 ? 259241196 : 268435455);
                        return;
                    }
                    PhotoViewer photoViewer41 = this.b;
                    TLRPC.Photo photo3 = (TLRPC.Photo) photoViewer41.h7.get(photoViewer41.R4);
                    if (photo3 == null || photo3.sizes.isEmpty()) {
                        return;
                    }
                    TLRPC.PhotoSize w = hk4.w(800, photo3.sizes);
                    TLRPC.PhotoSize w2 = hk4.w(90, photo3.sizes);
                    mfe h = mfe.h(this.b.X);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.B5 == h.n) {
                        ehd ehdVar = new ehd();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        ehdVar.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.X).sendRequest(ehdVar, new ui8(this, h, photo3, (byte) 2));
                        TLRPC.User b22 = kq7.w1(this.b.X).b2(Long.valueOf(h.n));
                        if (b22 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = w2.location;
                            userProfilePhoto.photo_big = w.location;
                            h.v(b22);
                            h.u(true);
                            e38.f(this.b.X).k(e38.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat O03 = kq7.w1(photoViewer42.X).O0(Long.valueOf(-this.b.B5));
                        if (O03 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        kq7.w1(this.b.X).z(-this.b.B5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = O03.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = w2.location;
                        chatPhoto.photo_big = w.location;
                        e38.f(this.b.X).k(2, 2);
                    }
                    this.b.k7 = oz5.i(w, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.h7.remove(photoViewer43.R4);
                    this.b.h7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    oz5 oz5Var9 = (oz5) photoViewer44.c7.get(photoViewer44.R4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.c7.remove(photoViewer45.R4);
                    this.b.c7.add(0, oz5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    oz5 oz5Var10 = (oz5) photoViewer46.d7.get(photoViewer46.R4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.d7.remove(photoViewer47.R4);
                    this.b.d7.add(0, oz5Var10);
                    PhotoViewer photoViewer48 = this.b;
                    Long l = (Long) photoViewer48.e7.get(photoViewer48.R4);
                    PhotoViewer photoViewer49 = this.b;
                    photoViewer49.e7.remove(photoViewer49.R4);
                    this.b.e7.add(0, l);
                    PhotoViewer photoViewer50 = this.b;
                    TLRPC.Message message2 = (TLRPC.Message) photoViewer50.f7.get(photoViewer50.R4);
                    PhotoViewer photoViewer51 = this.b;
                    photoViewer51.f7.remove(photoViewer51.R4);
                    this.b.f7.add(0, message2);
                    tp7 W0 = kq7.w1(this.b.X).W0(this.b.B5);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= W0.b.size()) {
                            break;
                        }
                        TLRPC.Photo photo4 = (TLRPC.Photo) W0.b.get(i8);
                        if (photo4 != null && photo4.id == photo3.id) {
                            W0.c(i8);
                            break;
                        }
                        i8++;
                    }
                    PhotoViewer photoViewer52 = this.b;
                    photoViewer52.R4 = -1;
                    photoViewer52.L1(0);
                    yp5 yp5Var = this.b.p1;
                    yp5Var.d.clear();
                    yp5Var.e.clear();
                    yp5Var.c.clear();
                    this.b.p1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.r1.m(photoViewer53.B5, photoViewer53.c5 == photoViewer53.b5 ? null : 1, 22);
                    final byte b7 = 0;
                    an.i3(new Runnable(this) { // from class: ur8
                        public final /* synthetic */ yr8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b7;
                            yr8 yr8Var = this.b;
                            switch (b62) {
                                case 0:
                                    t7 t7Var = yr8Var.b.s0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = yr8Var.b;
                                    photoViewer362.s0.u(19);
                                    photoViewer362.s0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = yr8Var.b;
                                    photoViewer372.s0.S(19);
                                    photoViewer372.s0.u(20);
                                    break;
                            }
                        }
                    }, 300L);
                    return;
                }
                PhotoViewer photoViewer54 = this.b;
                if (photoViewer54.H == null || photoViewer54.d == null) {
                    return;
                }
                vh7 vh7Var15 = photoViewer54.V4;
                if (vh7Var15 != null && !vh7Var15.r1) {
                    long D03 = vh7Var15.D0();
                    if (dm3.y(D03)) {
                        z = yg2.T(kq7.w1(this.b.X).O0(Long.valueOf(-D03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.H);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(qo6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.v4 || (!((oz5Var2 = photoViewer55.c5) == null || oz5Var2 == photoViewer55.b5) || ((vh7Var2 = photoViewer55.V4) != null && vh7Var2.T4()))) {
                                alertDialog$Builder3.k(qo6.M0(2131754036, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(qo6.Y(2131754037, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(qo6.Y(2131754038, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                vh7 vh7Var16 = this.b.V4;
                                if (vh7Var16 == null || !vh7Var16.C3()) {
                                    alertDialog$Builder3.k(qo6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(qo6.Y(2131754048, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(qo6.Y(2131754049, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(qo6.M0(2131754050, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(qo6.Y(2131754051, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(qo6.Y(2131754052, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        vh7Var3 = this.b.V4;
                        if (vh7Var3 != null && !vh7Var3.r1) {
                            D0 = vh7Var3.D0();
                            if (!dm3.B(D0)) {
                                boolean D = dm3.D(D0);
                                int i9 = this.b.X;
                                if (D) {
                                    user = kq7.w1(i9).b2(Long.valueOf(D0));
                                    O0 = null;
                                } else {
                                    O0 = kq7.w1(i9).O0(Long.valueOf(-D0));
                                    user = null;
                                }
                                if (user != null || !yg2.T(O0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.X).getCurrentTime();
                                    int i10 = this.b.X;
                                    int i11 = user != null ? kq7.w1(i10).Z2 : kq7.w1(i10).Y2;
                                    if ((user != null && user.id != mfe.h(this.b.X).e()) || O0 != null) {
                                        ?? r4 = user != null && kq7.w1(this.b.X).a3;
                                        vh7 vh7Var17 = this.b.V4;
                                        TLRPC.MessageAction messageAction = vh7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((vh7Var17.Z3() || r4 != false || yg2.N(O0)) && currentTime - this.b.V4.k.date <= i11)) {
                                            ?? frameLayout = new FrameLayout(this.b.H);
                                            al2 al2Var = new al2(1, this.a, this.b.H);
                                            al2Var.setBackgroundDrawable(ord.L0(false));
                                            if (O0 != null) {
                                                str2 = "Cancel";
                                                veVar = null;
                                                i2 = 2131752532;
                                                al2Var.e(qo6.M0(2131751463, "DeleteForAll"), "", false, false, false);
                                            } else {
                                                veVar = null;
                                                i2 = 2131752532;
                                                str2 = "Cancel";
                                                al2Var.e(qo6.Y(2131751462, "DeleteForUser", zfe.j(user)), "", false, false, false);
                                            }
                                            al2Var.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                            frameLayout.addView(al2Var, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            al2Var.setOnClickListener(new yf(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.K = (byte) 9;
                                            alertDialog$Builder3.j(qo6.M0(2131751521, "Delete"), new il8(this, zArr, (byte) 10));
                                            alertDialog$Builder3.g(qo6.M0(i2, str2), veVar);
                                            df dfVar3 = alertDialog$Builder3.a;
                                            this.b.c2(alertDialog$Builder3);
                                            textView = (TextView) dfVar3.d(-1);
                                            if (textView == null) {
                                                qsd.X(textView, ord.k7, this.b.z2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str2 = "Cancel";
                                    veVar = null;
                                    i2 = 2131752532;
                                    alertDialog$Builder3.j(qo6.M0(2131751521, "Delete"), new il8(this, zArr, (byte) 10));
                                    alertDialog$Builder3.g(qo6.M0(i2, str2), veVar);
                                    df dfVar32 = alertDialog$Builder3.a;
                                    this.b.c2(alertDialog$Builder3);
                                    textView = (TextView) dfVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752532;
                        str2 = "Cancel";
                        veVar = null;
                        alertDialog$Builder3.j(qo6.M0(2131751521, "Delete"), new il8(this, zArr, (byte) 10));
                        alertDialog$Builder3.g(qo6.M0(i2, str2), veVar);
                        df dfVar322 = alertDialog$Builder3.a;
                        this.b.c2(alertDialog$Builder3);
                        textView = (TextView) dfVar322.d(-1);
                        if (textView == null) {
                        }
                    }
                }
                z = false;
                ?? alertDialog$Builder32 = new AlertDialog$Builder(this.b.H);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                vh7Var3 = this.b.V4;
                if (vh7Var3 != null) {
                    D0 = vh7Var3.D0();
                    if (!dm3.B(D0)) {
                    }
                }
                i2 = 2131752532;
                str2 = "Cancel";
                veVar = null;
                alertDialog$Builder32.j(qo6.M0(2131751521, "Delete"), new il8(this, zArr2, (byte) 10));
                alertDialog$Builder32.g(qo6.M0(i2, str2), veVar);
                df dfVar3222 = alertDialog$Builder32.a;
                this.b.c2(alertDialog$Builder32);
                textView = (TextView) dfVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
