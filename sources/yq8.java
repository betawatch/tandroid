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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yq8 extends d6 {
    public final /* synthetic */ bqd a;
    public final /* synthetic */ PhotoViewer b;

    public yq8(PhotoViewer photoViewer, bqd bqdVar) {
        this.b = photoViewer;
        this.a = bqdVar;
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
                gk4.I(photoViewer.X);
                mz5 mz5Var = photoViewer.c5;
                File M = gk4.M(mz5Var == null ? null : mz5Var.f, PhotoViewer.p0(mz5Var), photoViewer.B5 != 0 || photoViewer.D5, true);
                File file = new File(gk4.B(4), M.getName());
                gk4.I(photoViewer.X);
                mz5 mz5Var2 = photoViewer.c5;
                File M2 = gk4.M(mz5Var2 != null ? mz5Var2.f : null, PhotoViewer.p0(mz5Var2), false, true);
                if (!M.exists() && !file.exists() && !M2.exists()) {
                    return false;
                }
            } else if (photoViewer.m7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03da, code lost:
    
        if (wr1.t(r0) != false) goto L197;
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
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v182 */
    /* JADX WARN: Type inference failed for: r2v183 */
    /* JADX WARN: Type inference failed for: r2v189 */
    /* JADX WARN: Type inference failed for: r2v72, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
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
        hh7 hh7Var;
        TLObject tLObject;
        mz5 mz5Var;
        TLRPC.Photo photo;
        String str;
        du1 du1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        mz5 mz5Var2;
        hh7 hh7Var2;
        hh7 hh7Var3;
        int i2;
        String str2;
        ve veVar;
        TextView textView;
        long D0;
        TLRPC.Chat O0;
        TLRPC.User user;
        ys8 ys8Var;
        boolean z2;
        ArrayList arrayList;
        ch7 d7;
        ?? r0;
        hh7 hh7Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        ch7 ch7Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            bs8 bs8Var = this.b.P1;
            if (bs8Var == null || !bs8Var.k0()) {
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
            if ((Build.VERSION.SDK_INT <= 28 || z31.b) && photoViewer2.H.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.H.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            qx1 qx1Var = photoViewer3.n4;
            if (qx1Var != null) {
                str4 = "ThisPhoto";
                ch7Var = qx1Var.d7(photoViewer3.V4.g1());
            } else {
                str4 = "ThisPhoto";
                ch7Var = null;
            }
            if (ch7Var != null) {
                arrayList2.addAll(ch7Var.d);
            } else {
                arrayList2.add(this.b.V4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    hh7 hh7Var5 = (hh7) arrayList2.get(i3);
                    if (hh7Var5.P3()) {
                        z6 = true;
                    } else if (hh7Var5.T4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.H, this.a);
                alertDialog$Builder.k(oo6.M0(2131745503, "SaveGroupMedia"));
                alertDialog$Builder.f(oo6.M0(2131745502, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.M = fqd.Yg;
                hh7 hh7Var6 = this.b.V4;
                String M0 = (hh7Var6 == null || !hh7Var6.T4() || this.b.V4.P3()) ? oo6.M0(2131743590, str4) : oo6.M0(2131743591, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M0, new ve(this) { // from class: qq8
                    public final /* synthetic */ yq8 b;

                    {
                        this.b = this;
                    }

                    @Override // ve
                    public final void o(df dfVar, int i4) {
                        File P;
                        byte b3 = b2;
                        yq8 yq8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = yq8Var.b;
                                arrayList3.add(photoViewer4.V4);
                                photoViewer4.k2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = yq8Var.b;
                                hh7 hh7Var7 = photoViewer5.V4;
                                if (hh7Var7 != null) {
                                    File file3 = null;
                                    if ((hh7.r1(hh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && hh7.r1(photoViewer5.V4.k).webpage != null && hh7.r1(photoViewer5.V4.k).webpage.document == null) {
                                        TLObject o0 = photoViewer5.o0(photoViewer5.R4, null);
                                        gk4.I(photoViewer5.X);
                                        P = gk4.M(o0, null, true, true);
                                    } else {
                                        gk4.I(photoViewer5.X);
                                        P = gk4.P(photoViewer5.V4.k, false, true);
                                    }
                                    boolean X4 = hh7.X4(photoViewer5.V4.k);
                                    boolean P3 = photoViewer5.V4.P3();
                                    if (P3) {
                                        TLRPC.Document document = hh7.r1(photoViewer5.V4.k) != null ? hh7.r1(photoViewer5.V4.k).document : null;
                                        if (document != null) {
                                            gk4.I(photoViewer5.X);
                                            File M = gk4.M(document, null, false, true);
                                            if (M == null || !M.exists()) {
                                                gk4.I(photoViewer5.X);
                                                file3 = gk4.M(document, null, true, true);
                                            } else {
                                                file3 = M;
                                            }
                                        }
                                    }
                                    if (!P3) {
                                        if (P != null && P.exists()) {
                                            MediaController.b0(P.toString(), photoViewer5.H, X4 ? 1 : 0, null, null, new tq8(yq8Var, X4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.e2();
                                            break;
                                        }
                                    } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer5.H, new pq8(yq8Var, (byte) 1));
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
                String G = (z4 || z6) ? oo6.G(arrayList2.size(), "AllNMedia", new Object[0]) : oo6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new ve() { // from class: vq8
                    /* JADX WARN: Type inference failed for: r1v0, types: [rq8] */
                    @Override // ve
                    public final void o(df dfVar, int i4) {
                        File P;
                        final yq8 yq8Var = yq8.this;
                        PhotoViewer photoViewer4 = yq8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: rq8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i5 = iArr3[0] + 1;
                                iArr3[0] = i5;
                                int i6 = iArr[0];
                                if (i5 == i6) {
                                    us8 us8Var = yq8.this.b.i0;
                                    boolean z13 = z10;
                                    int i7 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new w51(us8Var, null).m(i7 + (z14 ? 1 : 0) > 1 ? v51.w : z14 ? i6 > 1 ? v51.s : v51.r : z13 ? i6 > 1 ? v51.n : v51.h : i6 > 1 ? v51.f : v51.e, i6, -115203550, -1, null).j();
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
                            hh7 hh7Var7 = (hh7) arrayList3.get(i5);
                            if (hh7Var7 != null) {
                                File file3 = null;
                                if ((hh7.r1(hh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && hh7.r1(hh7Var7.k).webpage != null && hh7.r1(hh7Var7.k).webpage.document == null) {
                                    gk4.I(photoViewer4.X);
                                    P = gk4.M(photoViewer4.o0(photoViewer4.R4, null), null, true, true);
                                } else {
                                    gk4.I(photoViewer4.X);
                                    P = gk4.P(hh7Var7.k, false, true);
                                }
                                boolean X4 = hh7.X4(hh7Var7.k);
                                boolean P3 = hh7Var7.P3();
                                if (P3) {
                                    TLRPC.Document document = hh7.r1(hh7Var7.k) != null ? hh7.r1(hh7Var7.k).document : null;
                                    if (document != null) {
                                        gk4.I(photoViewer4.X);
                                        File M = gk4.M(document, null, false, true);
                                        if (M == null || !M.exists()) {
                                            gk4.I(photoViewer4.X);
                                            file3 = gk4.M(document, null, true, true);
                                        } else {
                                            file3 = M;
                                        }
                                    }
                                }
                                if (P3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(P.toString(), photoViewer4.H, 0, null, null, new ege() { // from class: sq8
                                            @Override // ege
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                rq8 rq8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        an.h3(rq8Var);
                                                        break;
                                                    case 1:
                                                        an.h3(rq8Var);
                                                        break;
                                                    default:
                                                        an.h3(rq8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer4.H, new ege() { // from class: sq8
                                            @Override // ege
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                rq8 rq8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        an.h3(rq8Var);
                                                        break;
                                                    case 1:
                                                        an.h3(rq8Var);
                                                        break;
                                                    default:
                                                        an.h3(rq8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!P3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(P.toString(), photoViewer4.H, X4 ? 1 : 0, null, null, new ege() { // from class: sq8
                                        @Override // ege
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            rq8 rq8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    an.h3(rq8Var);
                                                    break;
                                                case 1:
                                                    an.h3(rq8Var);
                                                    break;
                                                default:
                                                    an.h3(rq8Var);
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
                alertDialog$Builder.h(oo6.M0(2131752532, "Cancel"), new le8((byte) 11));
                df dfVar = alertDialog$Builder.a;
                dfVar.k(this.b.z0(fqd.dh));
                dfVar.show();
                View d = dfVar.d(-3);
                if (d instanceof TextView) {
                    int i4 = fqd.k7;
                    hrd.X((TextView) d, i4, this.b.z2);
                    d.setBackground(fqd.H0(an.M(3.0f), this.b.z0(i4)));
                    ViewGroup viewGroup = dfVar.x0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                dfVar.p(this.b.z0(fqd.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            hh7 hh7Var7 = photoViewer4.V4;
            if (hh7Var7 == null) {
                mz5 mz5Var3 = photoViewer4.c5;
                if (mz5Var3 != null) {
                    String p0 = PhotoViewer.p0(mz5Var3);
                    gk4.I(this.b.X);
                    PhotoViewer photoViewer5 = this.b;
                    mz5 mz5Var4 = photoViewer5.c5;
                    File M = gk4.M(mz5Var4 == null ? null : mz5Var4.f, p0, photoViewer5.B5 != 0 || photoViewer5.D5, true);
                    if (M != null && !M.exists()) {
                        gk4.I(this.b.X);
                        mz5 mz5Var5 = this.b.c5;
                        M = gk4.M(mz5Var5 == null ? null : mz5Var5.f, p0, false, true);
                    }
                    if (p0 != null) {
                        p0 = p0.toLowerCase();
                    }
                    r13 = p0 != null && (p0.equals("webm") || p0.equals("mp4") || p0.equals("gif"));
                    file = M;
                } else {
                    vs8 vs8Var = photoViewer4.m7;
                    if (vs8Var != null) {
                        file = vs8Var.b(photoViewer4.R4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.m7.a(photoViewer6.R4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(gk4.B(4), file.getName());
                }
                hh7 hh7Var8 = this.b.V4;
                r2 = hh7Var8 == null && hh7Var8.P3();
                if (r2 != false) {
                    TLRPC.Document document = hh7.r1(this.b.V4.k) != null ? hh7.r1(this.b.V4.k).document : null;
                    if (document != null) {
                        gk4.I(this.b.X);
                        file2 = gk4.N(document, false);
                        if (file2 == null || !file2.exists()) {
                            gk4.I(this.b.X);
                            file2 = gk4.N(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.e2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.H, r13, null, null, new tq8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.e2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.H, new pq8(this, b));
                    return;
                }
            }
            if ((hh7.r1(hh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && hh7.r1(this.b.V4.k).webpage != null && hh7.r1(this.b.V4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject o0 = photoViewer7.o0(photoViewer7.R4, null);
                gk4.I(this.b.X);
                file = gk4.N(o0, true);
                if (!file.exists()) {
                    file = new File(gk4.B(4), file.getName());
                }
            } else {
                gk4.I(this.b.X);
                file = gk4.O(this.b.V4.k);
            }
            a = this.b.V4.T4();
            r13 = a;
            if (file != null) {
                file = new File(gk4.B(4), file.getName());
            }
            hh7 hh7Var82 = this.b.V4;
            if (hh7Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                rl2 R = rl2.R();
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
                    jz6 jz6Var = new jz6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    qx1 qx1Var2 = photoViewer10.n4;
                    if (qx1Var2 != null) {
                        jz6Var.c = qx1Var2.y8;
                    }
                    photoViewer10.B(false, false);
                    Activity activity = this.b.H;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).v0(jz6Var, false, true);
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
                    hh7 hh7Var9 = photoViewer11.V4;
                    if (hh7Var9 != null) {
                        j = hh7Var9.D0();
                    }
                    if (cm3.B(j)) {
                        bundle2.putInt("enc_id", cm3.h(j));
                    } else if (cm3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat O02 = wp7.w1(this.b.X).O0(Long.valueOf(-j));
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
                    q28.f(this.b.X).k(q28.s, new Object[0]);
                    Activity activity2 = this.b.H;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.S() > 1 || an.S1();
                        qx1 qx1Var3 = new qx1(bundle2);
                        ys8 ys8Var2 = this.b.d;
                        if (ys8Var2 != null) {
                            ys8Var2.Y(qx1Var3);
                        }
                        r02.v0(qx1Var3, z10, true);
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
                if (photoViewer13.o4 == null || photoViewer13.d == null || (hh7Var4 = photoViewer13.V4) == null || (message = hh7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.V4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    gk4.I(this.b.X);
                    File Q = gk4.Q(this.b.V4.k);
                    if (Q != null && Q.exists()) {
                        str3 = Q.getAbsolutePath();
                    }
                }
                String str5 = str3;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                qx1 qx1Var4 = this.b.n4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new f17(0, str5, 0, false, 0, 0));
                this.b.p1(arrayList3, 0, 11, false, new wq8(), qx1Var4);
                this.b.V(null, null, false, null);
                this.b.v1();
                g13.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                hh7 hh7Var10 = photoViewer14.V4;
                if (hh7Var10 == null || !(photoViewer14.H instanceof LaunchActivity)) {
                    return;
                }
                if (!hh7Var10.r1) {
                    long D02 = hh7Var10.D0();
                    if (cm3.y(D02)) {
                        z2 = xg2.V(wp7.w1(this.b.X).O0(Long.valueOf(-D02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.H).P0(photoViewer15.V4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        qx1 qx1Var5 = photoViewer16.n4;
                        d7 = qx1Var5 != null ? qx1Var5.d7(photoViewer16.V4.g1()) : null;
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
                            yp3 yp3Var = new yp3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.V4);
                            PhotoViewer photoViewer17 = this.b;
                            yp3Var.H2 = new ek8(this, arrayList4, photoViewer17.n4, (byte) 2);
                            ((LaunchActivity) photoViewer17.H).v0(yp3Var, false, true);
                            this.b.B(false, false);
                            return;
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (!((hh7) arrayList.get(i5)).c4() || ((hh7) arrayList.get(i5)).T4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.H, this.a);
                        alertDialog$Builder2.k(oo6.M0(2131750503, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(oo6.M0(2131750502, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.M = fqd.Yg;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? oo6.M0(2131743590, "ThisPhoto") : oo6.M0(2131743591, "ThisMedia"), new ve(this) { // from class: qq8
                            public final /* synthetic */ yq8 b;

                            {
                                this.b = this;
                            }

                            @Override // ve
                            public final void o(df dfVar2, int i42) {
                                File P;
                                byte b32 = b3;
                                yq8 yq8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = yq8Var.b;
                                        arrayList32.add(photoViewer42.V4);
                                        photoViewer42.k2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = yq8Var.b;
                                        hh7 hh7Var72 = photoViewer52.V4;
                                        if (hh7Var72 != null) {
                                            File file3 = null;
                                            if ((hh7.r1(hh7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && hh7.r1(photoViewer52.V4.k).webpage != null && hh7.r1(photoViewer52.V4.k).webpage.document == null) {
                                                TLObject o02 = photoViewer52.o0(photoViewer52.R4, null);
                                                gk4.I(photoViewer52.X);
                                                P = gk4.M(o02, null, true, true);
                                            } else {
                                                gk4.I(photoViewer52.X);
                                                P = gk4.P(photoViewer52.V4.k, false, true);
                                            }
                                            boolean X4 = hh7.X4(photoViewer52.V4.k);
                                            boolean P3 = photoViewer52.V4.P3();
                                            if (P3) {
                                                TLRPC.Document document2 = hh7.r1(photoViewer52.V4.k) != null ? hh7.r1(photoViewer52.V4.k).document : null;
                                                if (document2 != null) {
                                                    gk4.I(photoViewer52.X);
                                                    File M2 = gk4.M(document2, null, false, true);
                                                    if (M2 == null || !M2.exists()) {
                                                        gk4.I(photoViewer52.X);
                                                        file3 = gk4.M(document2, null, true, true);
                                                    } else {
                                                        file3 = M2;
                                                    }
                                                }
                                            }
                                            if (!P3) {
                                                if (P != null && P.exists()) {
                                                    MediaController.b0(P.toString(), photoViewer52.H, X4 ? 1 : 0, null, null, new tq8(yq8Var, X4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.e2();
                                                    break;
                                                }
                                            } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(P.toString(), file3.toString(), photoViewer52.H, new pq8(yq8Var, (byte) 1));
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
                        alertDialog$Builder2.j(r0 != false ? oo6.G(arrayList.size(), "AllNPhotos", new Object[0]) : oo6.G(arrayList.size(), "AllNMedia", new Object[0]), new hk8(this, arrayList, (byte) 9));
                        alertDialog$Builder2.h(oo6.M0(2131752532, "Cancel"), new le8((byte) 12));
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.k(this.b.z0(fqd.dh));
                        dfVar2.show();
                        View d2 = dfVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i6 = fqd.k7;
                            hrd.X((TextView) d2, i6, this.b.z2);
                            d2.setBackground(fqd.H0(an.M(3.0f), this.b.z0(i6)));
                            ViewGroup viewGroup2 = dfVar2.x0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        dfVar2.p(this.b.z0(fqd.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.H).P0(photoViewer152.V4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                qx1 qx1Var52 = photoViewer162.n4;
                if (qx1Var52 != null) {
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
                    if (photoViewer19.H == null || (ys8Var = photoViewer19.d) == null) {
                        return;
                    }
                    ys8Var.I();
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
                                f31.u(photoViewer21.H, hh7.r1(photoViewer21.V4.k).webpage.url);
                                this.b.B(false, false);
                                return;
                            }
                            hh7 hh7Var11 = photoViewer21.V4;
                            if (hh7Var11 == null) {
                                vs8 vs8Var2 = photoViewer21.m7;
                                if (vs8Var2 != null) {
                                    boolean x2 = an.x2(vs8Var2.d(photoViewer21.R4), this.b.H);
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
                            bqd bqdVar = this.a;
                            if (!hh7Var11.T4() && !this.b.V4.c4() && !this.b.V4.E4()) {
                                z3 = false;
                            }
                            boolean v2 = an.v2(hh7Var11, activity3, bqdVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (v2) {
                                photoViewer23.B(false, false);
                                return;
                            } else {
                                photoViewer23.e2();
                                return;
                            }
                        } catch (Exception e) {
                            lk4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.H == null || (hh7Var = photoViewer24.V4) == null) {
                            return;
                        }
                        boolean z11 = hh7.r1(hh7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        hh7 hh7Var12 = this.b.V4;
                        if (z11) {
                            tLObject = hh7.r1(hh7Var12.k).photo;
                        } else if (!(hh7.r1(hh7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = hh7.r1(this.b.V4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.X3 = new xq8(this, photoViewer26.H, photoViewer26.V4, tLObject2, this.a);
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
                            zs8 zs8Var = photoViewer28.f5;
                            if (zs8Var != null) {
                                ImageReceiver imageReceiver = zs8Var.a;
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
                            gk4.I(photoViewer30.X).d(this.b.V4.I0());
                            this.b.x1(false);
                            this.b.m0.setTag(r2);
                            this.b.m0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        hh7 hh7Var13 = photoViewer31.V4;
                        if (hh7Var13 != null) {
                            TLRPC.Document I0 = hh7Var13.I0();
                            PhotoViewer photoViewer32 = this.b;
                            qx1 qx1Var6 = photoViewer32.n4;
                            if (qx1Var6 == null || (du1Var = qx1Var6.e0) == null) {
                                c57.e0(photoViewer32.X).c(I0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                du1Var.j(I0);
                            }
                            wp7.w1(this.b.X).L4(this.b.V4, I0);
                        } else {
                            vs8 vs8Var3 = photoViewer31.m7;
                            if (vs8Var3 == null) {
                                return;
                            }
                            TLObject d3 = vs8Var3.d(photoViewer31.R4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                c57.e0(this.b.X).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                wp7.w1(this.b.X).L4(this.b.m7.g(), document2);
                            }
                        }
                        us8 us8Var = this.b.i0;
                        if (us8Var != null) {
                            w51.a0(us8Var, this.a).o(v51.H, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            gk4.I(this.b.X);
                            mz5 mz5Var6 = this.b.c5;
                            File M2 = gk4.M(mz5Var6 == null ? null : mz5Var6.f, PhotoViewer.p0(mz5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.c5.p == 2;
                            if (z12) {
                                gk4.I(photoViewer33.X);
                                mz5 mz5Var7 = this.b.b5;
                                str = gk4.M(mz5Var7 == null ? null : mz5Var7.f, PhotoViewer.p0(mz5Var7), true, true).getAbsolutePath();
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
                            hh7 hh7Var14 = (hh7) photoViewer35.a7.get(photoViewer35.S4);
                            this.b.p5 = true;
                            final byte b5 = true ? (byte) 1 : (byte) 0;
                            an.i3(new Runnable(this) { // from class: uq8
                                public final /* synthetic */ yq8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    yq8 yq8Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            t7 t7Var = yq8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = yq8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = yq8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            wp7.w1(this.b.X).o4.N(hh7Var14, new gq8(this.b, b4));
                            return;
                        }
                        if (i == 20) {
                            this.b.p5 = false;
                            final byte b6 = 2;
                            an.i3(new Runnable(this) { // from class: uq8
                                public final /* synthetic */ yq8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b6;
                                    yq8 yq8Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            t7 t7Var = yq8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = yq8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = yq8Var.b;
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
                            eke ekeVar = this.b.o7;
                            if (ekeVar != null) {
                                ekeVar.j();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                mz5 mz5Var8 = photoViewer36.b5;
                                TLRPC.Photo photo2 = ((mz5Var8 == null || (photo = mz5Var8.l) == null) && ((mz5Var = photoViewer36.c5) == null || (photo = mz5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    dl.G(photoViewer36.X, photoViewer36.B5, new ta3(), photoViewer36.H, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.c3;
                        photoViewer37.c3 = z13;
                        cke.m0(photoViewer37.V4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        cke ckeVar = photoViewer38.J2;
                        if (ckeVar != null) {
                            ckeVar.r0(photoViewer38.c3);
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
                    TLRPC.PhotoSize w = gk4.w(800, photo3.sizes);
                    TLRPC.PhotoSize w2 = gk4.w(90, photo3.sizes);
                    aee h = aee.h(this.b.X);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.B5 == h.n) {
                        ufd ufdVar = new ufd();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        ufdVar.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.X).sendRequest(ufdVar, new oi5(this, h, photo3, (byte) 29));
                        TLRPC.User b22 = wp7.w1(this.b.X).b2(Long.valueOf(h.n));
                        if (b22 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = w2.location;
                            userProfilePhoto.photo_big = w.location;
                            h.v(b22);
                            h.u(true);
                            q28.f(this.b.X).k(q28.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat O03 = wp7.w1(photoViewer42.X).O0(Long.valueOf(-this.b.B5));
                        if (O03 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        wp7.w1(this.b.X).z(-this.b.B5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = O03.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = w2.location;
                        chatPhoto.photo_big = w.location;
                        q28.f(this.b.X).k(2, 2);
                    }
                    this.b.k7 = mz5.i(w, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.h7.remove(photoViewer43.R4);
                    this.b.h7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    mz5 mz5Var9 = (mz5) photoViewer44.c7.get(photoViewer44.R4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.c7.remove(photoViewer45.R4);
                    this.b.c7.add(0, mz5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    mz5 mz5Var10 = (mz5) photoViewer46.d7.get(photoViewer46.R4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.d7.remove(photoViewer47.R4);
                    this.b.d7.add(0, mz5Var10);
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
                    fp7 W0 = wp7.w1(this.b.X).W0(this.b.B5);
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
                    wp5 wp5Var = this.b.p1;
                    wp5Var.d.clear();
                    wp5Var.e.clear();
                    wp5Var.c.clear();
                    this.b.p1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.r1.m(photoViewer53.B5, photoViewer53.c5 == photoViewer53.b5 ? null : 1, 22);
                    final byte b7 = 0;
                    an.i3(new Runnable(this) { // from class: uq8
                        public final /* synthetic */ yq8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b7;
                            yq8 yq8Var = this.b;
                            switch (b62) {
                                case 0:
                                    t7 t7Var = yq8Var.b.s0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = yq8Var.b;
                                    photoViewer362.s0.u(19);
                                    photoViewer362.s0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = yq8Var.b;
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
                hh7 hh7Var15 = photoViewer54.V4;
                if (hh7Var15 != null && !hh7Var15.r1) {
                    long D03 = hh7Var15.D0();
                    if (cm3.y(D03)) {
                        z = xg2.T(wp7.w1(this.b.X).O0(Long.valueOf(-D03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.H);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(oo6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.v4 || (!((mz5Var2 = photoViewer55.c5) == null || mz5Var2 == photoViewer55.b5) || ((hh7Var2 = photoViewer55.V4) != null && hh7Var2.T4()))) {
                                alertDialog$Builder3.k(oo6.M0(2131754036, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(oo6.Y(2131754037, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(oo6.Y(2131754038, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                hh7 hh7Var16 = this.b.V4;
                                if (hh7Var16 == null || !hh7Var16.C3()) {
                                    alertDialog$Builder3.k(oo6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(oo6.Y(2131754048, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(oo6.Y(2131754049, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(oo6.M0(2131754050, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(oo6.Y(2131754051, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(oo6.Y(2131754052, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        hh7Var3 = this.b.V4;
                        if (hh7Var3 != null && !hh7Var3.r1) {
                            D0 = hh7Var3.D0();
                            if (!cm3.B(D0)) {
                                boolean D = cm3.D(D0);
                                int i9 = this.b.X;
                                if (D) {
                                    user = wp7.w1(i9).b2(Long.valueOf(D0));
                                    O0 = null;
                                } else {
                                    O0 = wp7.w1(i9).O0(Long.valueOf(-D0));
                                    user = null;
                                }
                                if (user != null || !xg2.T(O0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.X).getCurrentTime();
                                    int i10 = this.b.X;
                                    int i11 = user != null ? wp7.w1(i10).Z2 : wp7.w1(i10).Y2;
                                    if ((user != null && user.id != aee.h(this.b.X).e()) || O0 != null) {
                                        ?? r4 = user != null && wp7.w1(this.b.X).a3;
                                        hh7 hh7Var17 = this.b.V4;
                                        TLRPC.MessageAction messageAction = hh7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((hh7Var17.Z3() || r4 != false || xg2.N(O0)) && currentTime - this.b.V4.k.date <= i11)) {
                                            ?? frameLayout = new FrameLayout(this.b.H);
                                            zk2 zk2Var = new zk2(1, this.a, this.b.H);
                                            zk2Var.setBackgroundDrawable(fqd.L0(false));
                                            if (O0 != null) {
                                                str2 = "Cancel";
                                                veVar = null;
                                                i2 = 2131752532;
                                                zk2Var.e(oo6.M0(2131751463, "DeleteForAll"), "", false, false, false);
                                            } else {
                                                veVar = null;
                                                i2 = 2131752532;
                                                str2 = "Cancel";
                                                zk2Var.e(oo6.Y(2131751462, "DeleteForUser", nee.j(user)), "", false, false, false);
                                            }
                                            zk2Var.setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                            frameLayout.addView(zk2Var, hyg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            zk2Var.setOnClickListener(new yf(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.K = (byte) 9;
                                            alertDialog$Builder3.j(oo6.M0(2131751521, "Delete"), new hk8(this, zArr, (byte) 10));
                                            alertDialog$Builder3.g(oo6.M0(i2, str2), veVar);
                                            df dfVar3 = alertDialog$Builder3.a;
                                            this.b.c2(alertDialog$Builder3);
                                            textView = (TextView) dfVar3.d(-1);
                                            if (textView == null) {
                                                hrd.X(textView, fqd.k7, this.b.z2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str2 = "Cancel";
                                    veVar = null;
                                    i2 = 2131752532;
                                    alertDialog$Builder3.j(oo6.M0(2131751521, "Delete"), new hk8(this, zArr, (byte) 10));
                                    alertDialog$Builder3.g(oo6.M0(i2, str2), veVar);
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
                        alertDialog$Builder3.j(oo6.M0(2131751521, "Delete"), new hk8(this, zArr, (byte) 10));
                        alertDialog$Builder3.g(oo6.M0(i2, str2), veVar);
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
                hh7Var3 = this.b.V4;
                if (hh7Var3 != null) {
                    D0 = hh7Var3.D0();
                    if (!cm3.B(D0)) {
                    }
                }
                i2 = 2131752532;
                str2 = "Cancel";
                veVar = null;
                alertDialog$Builder32.j(oo6.M0(2131751521, "Delete"), new hk8(this, zArr2, (byte) 10));
                alertDialog$Builder32.g(oo6.M0(i2, str2), veVar);
                df dfVar3222 = alertDialog$Builder32.a;
                this.b.c2(alertDialog$Builder32);
                textView = (TextView) dfVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
