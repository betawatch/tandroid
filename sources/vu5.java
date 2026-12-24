// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vu5 implements tw7 {
    public fc7 E;
    public String F;
    public boolean G;
    public boolean I;
    public final boolean J;
    public TLRPC.User M;
    public TLRPC.InputFile N;
    public TLRPC.InputFile O;
    public TLRPC.VideoSize P;
    public double Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public byte V;
    public final byte W;
    public float X;
    public e a;
    public uu5 b;
    public u22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = znc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    /* JADX WARN: Multi-variable type inference failed */
    public vu5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            uf4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            uf4.I(i).b(this.x, false);
        }
        uu5 uu5Var = this.b;
        if (uu5Var != null) {
            uu5Var.T();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.E = null;
        if (this.G) {
            this.e.e0(null);
            this.a = null;
            this.b = null;
        }
    }

    public final void c() {
        this.U = false;
        if (this.w == null && this.x == null && this.E == null) {
            this.a = null;
            this.b = null;
        } else {
            this.G = true;
        }
        u22 u22Var = this.c;
        if (u22Var != null) {
            u22Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        gh0 gh0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        u22 u22Var = this.c;
        if (u22Var == null) {
            u22 u22Var2 = new u22(this.a.getParentActivity(), this.a, this.S, this.T);
            this.c = u22Var2;
            byte b = this.R ? (byte) 2 : (byte) 1;
            uu5 uu5Var = this.b;
            if (uu5Var == null || !uu5Var.x()) {
                gh0Var = null;
            } else {
                uu5 uu5Var2 = this.b;
                Objects.requireNonNull(uu5Var2);
                gh0Var = new gh0(uu5Var2, (byte) 3);
            }
            u22Var2.Z1 = b;
            u22Var2.a2 = gh0Var;
            u22Var2.b2 = false;
            i22 i22Var = u22Var2.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var2.p1;
            if (i22Var == null || i22Var == chatAttachAlertPhotoLayout) {
                u22Var2.B2.setVisibility(8);
            }
            byte b2 = u22Var2.Z1;
            jy0 jy0Var = u22Var2.v2;
            if (b2 == 2) {
                jy0Var.setText(wi6.M0(2131752077, null));
            } else {
                jy0Var.setText(wi6.M0(2131752079, null));
            }
            if (chatAttachAlertPhotoLayout != null) {
                u22 u22Var3 = chatAttachAlertPhotoLayout.d;
                chatAttachAlertPhotoLayout.B1 = (u22Var3.Z1 == 0 || u22Var3.G0) ? false : true;
            }
            u22Var = this.c;
            u22Var.d3 = new ru5(this);
            u22Var.V0 = this;
        }
        jy0 jy0Var2 = u22Var.v2;
        byte b3 = this.V;
        if (b3 == 1) {
            jy0Var2.setText(wi6.a0("SetPhotoFor", null, 2131745102, this.M.first_name));
        } else if (b3 == 2) {
            jy0Var2.setText(wi6.a0("SuggestPhotoFor", null, 2131743883, this.M.first_name));
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uu5 uu5Var;
        e eVar;
        int i3 = xw7.Y1;
        int i4 = xw7.X1;
        int i5 = this.d;
        int i6 = xw7.W1;
        if (i == i6 || i == i4) {
            String str = (String) objArr[0];
            if (str.equals(this.w)) {
                this.w = null;
                if (i == i6) {
                    this.N = (TLRPC.InputFile) objArr[1];
                }
            } else {
                if (!str.equals(this.x)) {
                    return;
                }
                this.x = null;
                if (i == i6) {
                    this.O = (TLRPC.InputFile) objArr[1];
                }
            }
            if (this.w == null && this.x == null && this.E == null) {
                if (i == i6) {
                    this.X = 1.0f;
                }
                xw7.f(i5).n(this, i6);
                xw7.f(i5).n(this, i3);
                xw7.f(i5).n(this, i4);
                if (i == i6 && (uu5Var = this.b) != null) {
                    uu5Var.U(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
                }
                b();
                return;
            }
            return;
        }
        if (i == i3) {
            String str2 = (String) objArr[0];
            String str3 = this.E != null ? this.x : this.w;
            if (this.b == null || !str2.equals(str3)) {
                return;
            }
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            uu5 uu5Var2 = this.b;
            this.X = min;
            uu5Var2.I(min);
            return;
        }
        int i7 = xw7.U1;
        int i8 = xw7.T1;
        int i9 = xw7.b2;
        int i10 = xw7.a2;
        if (i == i10 || i == i9 || i == i8 || i == i7) {
            String str4 = (String) objArr[0];
            this.X = 1.0f;
            if (str4.equals(this.w)) {
                xw7.f(i5).n(this, i10);
                xw7.f(i5).n(this, i9);
                xw7.f(i5).n(this, i8);
                xw7.f(i5).n(this, i7);
                this.w = null;
                if (i == i10 || i == i8) {
                    r(false, fu5.H(this.F, null, 800.0f, 800.0f, true), null);
                    return;
                }
                this.e.e0(null);
                uu5 uu5Var3 = this.b;
                if (uu5Var3 != null) {
                    uu5Var3.T();
                    return;
                }
                return;
            }
            return;
        }
        int i11 = xw7.e2;
        int i12 = xw7.d2;
        int i13 = xw7.c2;
        if (i == i11) {
            if (((fc7) objArr[0]) != this.E || this.a == null) {
                return;
            }
            xw7.f(i5).n(this, i13);
            xw7.f(i5).n(this, i11);
            xw7.f(i5).n(this, i12);
            b();
            return;
        }
        if (i != i12) {
            if (i == i13 && ((fc7) objArr[0]) == this.E && (eVar = this.a) != null) {
                this.x = (String) objArr[1];
                eVar.getFileLoader().j0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                return;
            }
            return;
        }
        if (((fc7) objArr[0]) != this.E || this.a == null) {
            return;
        }
        String str5 = (String) objArr[1];
        long longValue = ((Long) objArr[2]).longValue();
        long longValue2 = ((Long) objArr[3]).longValue();
        this.a.getFileLoader().p(str5, false, longValue, longValue2, null);
        if (longValue2 != 0) {
            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
            double d = this.Q;
            if (d > longValue3) {
                this.Q = longValue3;
            } else {
                longValue3 = d;
            }
            Bitmap r = pia.r(str5, (long) (longValue3 * 1000.0d), null, true);
            if (r != null) {
                uf4.I(i5);
                File M = uf4.M(this.n, null, true, true);
                if (M != null) {
                    if (l21.a) {
                        zf4.d("delete file " + M);
                    }
                    M.delete();
                }
                uf4.I(i5);
                File M2 = uf4.M(this.h, null, true, true);
                if (M2 != null) {
                    if (l21.a) {
                        zf4.d("delete file " + M2);
                    }
                    M2.delete();
                }
                this.h = fu5.U(r, 800.0f, 800.0f, 80, xw7.q5, xw7.q5);
                TLRPC.PhotoSize U = fu5.U(r, 150.0f, 150.0f, 80, xw7.f2, xw7.f2);
                this.n = U;
                if (U != null) {
                    try {
                        uf4.I(i5);
                        fu5.z().L(new BitmapDrawable(BitmapFactory.decodeFile(uf4.M(this.n, null, true, true).getAbsolutePath())), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                    } catch (Throwable unused) {
                    }
                }
            }
            xw7.f(i5).n(this, i13);
            xw7.f(i5).n(this, i11);
            xw7.f(i5).n(this, i12);
            this.y = str5;
            this.x = str5;
            this.E = null;
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        fc7 fc7Var;
        boolean z2;
        Bitmap H;
        if (arrayList.isEmpty()) {
            return;
        }
        oia oiaVar = (oia) arrayList.get(0);
        Bitmap bitmap = null;
        if ((oiaVar.o || oiaVar.k != null) && !oiaVar.p) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            fc7Var = new fc7(znc.t0, tL_message, false, false);
            fc7Var.k.attachPath = new File(uf4.B(4), hqa.p() + "_avatar.mp4").getAbsolutePath();
            fc7Var.r0 = oiaVar.k;
            fc7Var.s = oiaVar.v;
            bitmap = fu5.H(oiaVar.e, null, 800.0f, 800.0f, true);
        } else {
            String str = oiaVar.c;
            if (str == null) {
                bw6 bw6Var = oiaVar.l;
                if (bw6Var != null) {
                    TLRPC.Photo photo = bw6Var.K;
                    ImageReceiver imageReceiver = this.e;
                    int i = this.d;
                    if (photo != null) {
                        TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
                        if (y != null) {
                            uf4.I(i);
                            File M = uf4.M(y, null, true, true);
                            this.F = M.getAbsolutePath();
                            if (!M.exists()) {
                                uf4.I(i);
                                M = uf4.M(y, null, false, true);
                                if (!M.exists()) {
                                    M = null;
                                }
                            }
                            if (M != null) {
                                H = fu5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                xw7.f(i).a(this, xw7.a2);
                                xw7.f(i).a(this, xw7.b2);
                                this.w = uf4.t(null, y.location);
                                imageReceiver.b0(gu5.i(y, oiaVar.l.K), null, null, "jpg", null, 1);
                            }
                        }
                        H = null;
                    } else if (bw6Var.C != null) {
                        File file = new File(uf4.B(4), Utilities.a(oiaVar.l.C) + "." + fu5.x(oiaVar.l.C, "jpg"));
                        this.F = file.getAbsolutePath();
                        if (!file.exists() || file.length() == 0) {
                            this.w = oiaVar.l.C;
                            xw7.f(i).a(this, xw7.T1);
                            xw7.f(i).a(this, xw7.U1);
                            imageReceiver.c0(oiaVar.l.C, null, null, "jpg", 1L);
                        } else {
                            H = fu5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                        }
                    }
                }
                z2 = z;
                fc7Var = null;
                r(z2, bitmap, fc7Var);
            }
            H = fu5.H(str, null, 800.0f, 800.0f, true);
            fc7Var = null;
            bitmap = H;
        }
        z2 = z;
        r(z2, bitmap, fc7Var);
    }

    public final boolean f(Dialog dialog) {
        u22 u22Var = this.c;
        if (u22Var == null || dialog != u22Var) {
            return false;
        }
        u22Var.p1.r0(false);
        this.c.d();
        this.c.p1.A0(true);
        return true;
    }

    public final boolean g() {
        return (this.w == null && this.x == null && this.E == null) ? false : true;
    }

    public final void h(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d();
                u22 u22Var = this.c;
                if (u22Var != null) {
                    u22Var.p1.F0(i, intent, this.f);
                }
                this.f = null;
                return;
            }
            if (i == 13) {
                this.a.getParentActivity().overridePendingTransition(R.anim.alpha_in, R.anim.alpha_out);
                PhotoViewer.s0().U1(null, this.a, null);
                o(this.f, null, bm.P0(this.f), false);
                bm.e(this.f);
                this.f = null;
                return;
            }
            byte b = 14;
            if (i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                bm.g3(new ek5(this, intent.getData(), b));
                return;
            }
            if (i == 15) {
                p(this.f, null, true);
                bm.e(this.f);
                this.f = null;
            }
        }
    }

    public final void i() {
        u22 u22Var = this.c;
        if (u22Var != null) {
            u22Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        u22 u22Var = this.c;
        if (u22Var != null) {
            if (i == 17) {
                u22Var.p1.k0(false);
                this.c.p1.p0();
            } else if (i == 4) {
                u22Var.p1.p0();
            }
        }
    }

    public final void k() {
        u22 u22Var = this.c;
        if (u22Var != null) {
            u22Var.G0();
        }
    }

    public final void l() {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        try {
            if (this.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                this.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                return;
            }
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            File r0 = bm.r0(null, false);
            if (r0 != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Activity parentActivity = this.a.getParentActivity();
                    a.d();
                    intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                    intent.addFlags(2);
                    intent.addFlags(1);
                } else {
                    intent.putExtra("output", Uri.fromFile(r0));
                }
                this.f = r0.getAbsolutePath();
            }
            this.a.startActivityForResult(intent, 13);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void m() {
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        if (Build.VERSION.SDK_INT < 33 || parentActivity == null) {
            if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, xw7.g2);
                return;
            }
        } else if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, xw7.g2);
            return;
        }
        ei8 ei8Var = new ei8(this.R ? 3 : 1, false, false, null);
        ei8Var.F = this.K;
        ei8Var.Y = new en4((Object) this, (byte) 8);
        this.a.presentFragment(ei8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        ly0 ly0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        this.U = false;
        this.V = i;
        boolean z2 = this.H;
        e eVar2 = this.a;
        if (z2) {
            if (eVar2 == null || eVar2.getParentActivity() == null) {
                return;
            }
            d();
            u22 u22Var = this.c;
            u22Var.Y2 = this.I;
            u22Var.X0(1, false);
            this.c.p1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.c.v0();
            u22 u22Var2 = this.c;
            u22Var2.R = onDismissListener;
            byte b2 = this.V;
            if (b2 != 0) {
                u22Var2.R0 = new tu5(b2, this.M);
            }
            this.a.showDialog(u22Var2);
            return;
        }
        ry0 j = vu8.j(eVar2.getParentActivity(), false, 1, null);
        if (i == 1) {
            j.O = wi6.a0("SetPhotoFor", null, 2131745102, this.M.first_name);
            j.P = true;
        } else if (i == 2) {
            j.O = wi6.a0("SuggestPhotoFor", null, 2131743883, this.M.first_name);
            j.P = true;
        } else {
            j.O = wi6.M0(2131752079, null);
            j.P = true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        o40.t(null, 2131752069, arrayList, R.drawable.msg_camera, arrayList2);
        arrayList3.add(0);
        if (this.R) {
            o40.t(null, 2131752076, arrayList, R.drawable.msg_video, arrayList2);
            arrayList3.add(4);
        }
        o40.t(null, 2131752084, arrayList, R.drawable.msg_photos, arrayList2);
        arrayList3.add(1);
        if (this.K) {
            o40.t(null, 2131752082, arrayList, R.drawable.msg_search, arrayList2);
            arrayList3.add(2);
        }
        if (z) {
            o40.t(null, 2131751470, arrayList, R.drawable.msg_delete, arrayList2);
            arrayList3.add(3);
        }
        int[] iArr = new int[arrayList2.size()];
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        qu5 qu5Var = new qu5(this, arrayList3, runnable, b);
        j.L = charSequenceArr;
        j.M = iArr;
        j.K = qu5Var;
        j.G0 = onDismissListener;
        this.a.showDialog(j);
        if (z) {
            int size2 = arrayList.size() - 1;
            int i3 = p0c.k7;
            int v0 = p0c.v0(null, i3, false);
            int i4 = p0c.j7;
            j.t0(size2, v0, p0c.v0(null, i4, false));
            int size3 = arrayList.size() - 1;
            if (size3 < 0 || size3 >= j.v0.size() || (ly0Var = (ly0) j.v0.get(size3)) == null || ly0Var.getTextView() == null || ly0Var.getImageView() == null) {
                return;
            }
            r1c.X(ly0Var.getTextView(), i3, null);
            r1c.s(ly0Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        xv6 xv6Var = new xv6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        xv6Var.m(pair);
        xv6Var.b = z;
        xv6Var.c = str2;
        arrayList.add(xv6Var);
        PhotoViewer.s0().U1(null, this.a, null);
        PhotoViewer.s0().p1(arrayList, 0, 1, false, new su5(this, arrayList), null);
        PhotoViewer.s0().Q = true;
    }

    public final void p(String str, String str2, boolean z) {
        o(str, str2, new Pair(0, 0), z);
    }

    public final void q() {
        if (this.a == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        rj8 rj8Var = new rj8(0, null, hashMap, arrayList, 1, false, null, this.S);
        sl4 sl4Var = new sl4();
        sl4Var.d = this;
        sl4Var.b = hashMap;
        sl4Var.c = arrayList;
        rj8Var.t0 = sl4Var;
        rj8Var.k0(1, false);
        rj8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(rj8Var);
        } else {
            eVar.presentFragment(rj8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, fc7 fc7Var) {
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            this.P = fc7Var == null ? null : fc7Var.s;
            this.h = fu5.U(bitmap, 800.0f, 800.0f, 80, xw7.q5, xw7.q5);
            TLRPC.PhotoSize U = fu5.U(bitmap, 150.0f, 150.0f, 80, xw7.f2, xw7.f2);
            this.n = U;
            if (U != null) {
                try {
                    uf4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(uf4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    fu5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                znc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(uf4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = nu9.l(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (fc7Var == null || fc7Var.r0 == null) {
                        uu5 uu5Var = this.b;
                        if (uu5Var != null) {
                            uu5Var.O(z, false);
                        }
                        this.s = false;
                    } else {
                        if (this.J && !pk7.u1(this.d).n4.S0.f) {
                            uu5 uu5Var2 = this.b;
                            if (uu5Var2 != null) {
                                uu5Var2.O(z, true);
                            }
                            uu5 uu5Var3 = this.b;
                            if (uu5Var3 != null) {
                                uu5Var3.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.U(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = fc7Var;
                        fsc fscVar = fc7Var.r0;
                        long j = fscVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (fscVar.c - j) / 1000000.0d;
                        fscVar.Y = false;
                        xw7.f(this.d).a(this, xw7.c2);
                        xw7.f(this.d).a(this, xw7.e2);
                        xw7.f(this.d).a(this, xw7.d2);
                        MediaController.y().e0(fc7Var, true, true, false);
                        this.w = null;
                        uu5 uu5Var4 = this.b;
                        if (uu5Var4 != null) {
                            uu5Var4.O(z, true);
                        }
                        this.s = true;
                    }
                    xw7.f(this.d).a(this, xw7.W1);
                    xw7.f(this.d).a(this, xw7.Y1);
                    xw7.f(this.d).a(this, xw7.X1);
                    if (this.w != null) {
                        uf4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                uu5 uu5Var5 = this.b;
                if (uu5Var5 != null) {
                    uu5Var5.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(xv6 xv6Var) {
        Bitmap H;
        String str = xv6Var.h;
        if (str == null) {
            str = xv6Var.I;
        }
        fc7 fc7Var = null;
        if ((xv6Var.b || xv6Var.s != null) && !xv6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            fc7 fc7Var2 = new fc7(znc.t0, tL_message, false, false);
            fc7Var2.k.attachPath = new File(uf4.B(4), hqa.p() + "_avatar.mp4").getAbsolutePath();
            fc7Var2.r0 = xv6Var.s;
            fc7Var2.s = xv6Var.S;
            H = fu5.H(xv6Var.c, null, 800.0f, 800.0f, true);
            fc7Var = fc7Var2;
        } else {
            H = fu5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, fc7Var);
    }
}
