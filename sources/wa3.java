// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wa3 extends mc9 {
    public static final /* synthetic */ int x3 = 0;
    public boolean f3;
    public int g3;
    public final v86 h3;
    public final ua3 i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final float[] l3;
    public final int[] m3;
    public final ArrayList n3;
    public va3[] o3;
    public va3[] p3;
    public final boolean[] q3;
    public long r3;
    public long s3;
    public long t3;
    public boolean u3;
    public ta3 v3;
    public final /* synthetic */ za3 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa3(za3 za3Var, Activity activity) {
        super(activity, null);
        e25 e25Var;
        this.w3 = za3Var;
        this.f3 = false;
        this.g3 = 0;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new float[7];
        this.m3 = new int[7];
        this.n3 = new ArrayList();
        this.q3 = new boolean[7];
        e25Var = ((e) za3Var).glassEngine;
        e25Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        v86 v86Var = new v86();
        this.h3 = v86Var;
        setLayoutManager(v86Var);
        ua3 ua3Var = new ua3(this, (byte) 0);
        this.i3 = ua3Var;
        setAdapter(ua3Var);
        y1();
        setOnItemClickListener(new u(this, (byte) 19));
        yd3 yd3Var = new yd3();
        yd3Var.n(220L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        setItemAnimator(yd3Var);
        ch0.i(this, za3Var.h, za3Var.n, ol.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        za3 za3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) za3Var).currentAccount;
            return t7b.c(i2).d(this.g3 - 1, i);
        }
        i3 = ((e) za3Var).currentAccount;
        long d = t7b.c(i3).d(0, i);
        i4 = ((e) za3Var).currentAccount;
        long d2 = t7b.c(i4).d(1, i) + d;
        i5 = ((e) za3Var).currentAccount;
        return t7b.c(i5).d(2, i) + d2;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.g3;
        za3 za3Var = this.w3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) za3Var).currentAccount;
            return t7b.c(i).h[this.g3 - 1];
        }
        i2 = ((e) za3Var).currentAccount;
        long j = t7b.c(i2).h[0];
        i3 = ((e) za3Var).currentAccount;
        long j2 = t7b.c(i3).h[1];
        i4 = ((e) za3Var).currentAccount;
        long[] jArr = {j, j2, t7b.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.g3;
        za3 za3Var = this.w3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) za3Var).currentAccount;
            return t7b.c(i2).e(this.g3 - 1, i);
        }
        i3 = ((e) za3Var).currentAccount;
        long e = t7b.c(i3).e(0, i);
        i4 = ((e) za3Var).currentAccount;
        long e2 = t7b.c(i4).e(1, i) + e;
        i5 = ((e) za3Var).currentAccount;
        return t7b.c(i5).e(2, i) + e2;
    }

    public final void J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        this.r3 = G1(6) + I1(6);
        this.s3 = G1(6);
        this.t3 = I1(6);
        if (this.o3 == null) {
            this.o3 = new va3[7];
        }
        if (this.p3 == null) {
            this.p3 = new va3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = za3.y;
            int length = iArr.length;
            float[] fArr = this.l3;
            if (i14 >= length) {
                Arrays.sort(this.o3, new b23((byte) 3));
                ol.b3(fArr, this.m3);
                Arrays.fill(this.q3, true);
                return;
            }
            int i15 = iArr[i14];
            long G1 = G1(i15) + I1(i15);
            va3[] va3VarArr = this.p3;
            va3[] va3VarArr2 = this.o3;
            long G12 = G1(iArr[i14]);
            long I1 = I1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.g3;
            za3 za3Var = this.w3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) za3Var).currentAccount;
                    int i18 = t7b.c(i11).f[0][i16];
                    i12 = ((e) za3Var).currentAccount;
                    int i19 = t7b.c(i12).f[1][i16] + i18;
                    i13 = ((e) za3Var).currentAccount;
                    i3 = t7b.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.g3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) za3Var).currentAccount;
                        i7 = t7b.c(i6).e[this.g3 - 1][i4];
                    } else {
                        i8 = ((e) za3Var).currentAccount;
                        int i20 = t7b.c(i8).e[0][i4];
                        i9 = ((e) za3Var).currentAccount;
                        int i21 = t7b.c(i9).e[1][i4] + i20;
                        i10 = ((e) za3Var).currentAccount;
                        i7 = t7b.c(i10).e[2][i4] + i21;
                    }
                    va3 va3Var = new va3();
                    va3Var.d = i14;
                    va3Var.c = G1;
                    va3Var.b = true;
                    va3Var.e = G12;
                    va3Var.g = i3;
                    va3Var.f = I1;
                    va3Var.h = i7;
                    va3VarArr2[i14] = va3Var;
                    va3VarArr[i14] = va3Var;
                    fArr[i14] = G1 / this.r3;
                    i14++;
                }
            }
            i2 = ((e) za3Var).currentAccount;
            i3 = t7b.c(i2).f[this.g3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.g3;
            if (i5 != 1) {
            }
            i6 = ((e) za3Var).currentAccount;
            i7 = t7b.c(i6).e[this.g3 - 1][i4];
            va3 va3Var2 = new va3();
            va3Var2.d = i14;
            va3Var2.c = G1;
            va3Var2.b = true;
            va3Var2.e = G12;
            va3Var2.g = i3;
            va3Var2.f = I1;
            va3Var2.h = i7;
            va3VarArr2[i14] = va3Var2;
            va3VarArr[i14] = va3Var2;
            fArr[i14] = G1 / this.r3;
            i14++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(boolean z) {
        int i;
        String str;
        int i2;
        String M0;
        SpannableString spannableString;
        int i3;
        SpannableString spannableString2;
        char c;
        boolean z2;
        CharSequence concat;
        ArrayList arrayList = this.j3;
        arrayList.clear();
        ArrayList arrayList2 = this.k3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ra3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.r3 > 0 ? pf6.a0(null, null, 2131742352, pf6.D0().y0().format(H1())) : pf6.a0(null, null, 2131747907, pf6.D0().y0().format(H1()));
        arrayList2.add(new ra3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            va3[] va3VarArr = this.o3;
            if (i5 >= va3VarArr.length) {
                break;
            }
            va3 va3Var = va3VarArr[i5];
            long j2 = j;
            long j3 = va3Var.c;
            int i6 = va3Var.d;
            if (this.u3) {
                c = 2;
            } else {
                c = 2;
                if (!this.n3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.m3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new zdc(ol.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new qa3(), 0, spannableString3.length(), 33);
                        int i8 = za3.w[i6];
                        int[] iArr = za3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = pf6.M0(za3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = pf6.M0(za3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new ra3(i5, i8, i9, i10, concat, ol.j0(j3, false, false)));
                    }
                    i5++;
                    j = j2;
                }
            }
            z2 = true;
            if (j3 <= j2) {
            }
            int i72 = this.m3[i6];
            SpannableString spannableString32 = new SpannableString(i72 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i72)));
            spannableString32.setSpan(new zdc(ol.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new qa3(), 0, spannableString32.length(), 33);
            int i82 = za3.w[i6];
            int[] iArr2 = za3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new ra3(i5, i82, i92, i102, concat, ol.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = xtb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            stb stbVar = this.o2;
            vub.x(this, mutate, i11, stbVar, mode);
            mutate.setBounds(0, ol.M(2.0f), ol.M(16.0f), ol.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            vub.x(this, mutate2, i11, stbVar, mode);
            mutate2.setBounds(0, ol.M(2.0f), ol.M(16.0f), ol.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((ra3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.q3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    va3 va3Var2 = this.o3[i13];
                    int[] iArr3 = za3.y;
                    int i14 = va3Var2.d;
                    int i15 = va3Var2.g;
                    int i16 = va3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = va3Var2.f;
                    spannableString = spannableString4;
                    long j6 = va3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ra3.b(pf6.H(',', "OutgoingCallsCount", i16), ol.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, ra3.b(pf6.H(',', "IncomingCallsCount", i15), ol.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ra3.b(TextUtils.concat(spannableString, " ", ol.T2(pf6.H(',', "FilesSentCount", i16))), ol.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, ra3.b(TextUtils.concat(spannableString2, " ", ol.T2(pf6.H(',', "FilesReceivedCount", i15))), ol.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ra3.b(TextUtils.concat(spannableString, " ", pf6.M0(2131752624, null)), ol.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, ra3.b(TextUtils.concat(spannableString2, " ", pf6.M0(2131752625, null)), ol.j0(j6, false, false)));
                        }
                    }
                    i3 = 1;
                }
                i12 += i3;
                spannableString5 = spannableString2;
                spannableString4 = spannableString;
                i4 = 1;
            }
            arrayList2.addAll(arrayList3);
            if (!this.u3) {
                arrayList2.add(new ra3(3, pf6.M0(2131751632, null).concat("\n")));
            }
        }
        if (!this.u3) {
            arrayList2.add(new ra3(4, pf6.M0(2131743612, null)));
            arrayList2.add(new ra3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, pf6.M0(2131752624, null), ol.j0(this.t3, false, false)));
            arrayList2.add(new ra3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, pf6.M0(2131752625, null), ol.j0(this.s3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new ra3(3, a0));
        }
        if (this.g3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new ra3(i, false));
            }
            arrayList2.add(new ra3(-2, R.drawable.msg_download_settings, -11565578, -13276952, pf6.M0(2131753756, null), null));
            int i18 = this.g3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = pf6.M0(2131753753, null);
                } else {
                    str = null;
                    M0 = pf6.M0(2131753754, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = pf6.M0(2131753755, null);
            }
            arrayList2.add(new ra3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new ra3(5, pf6.M0(2131745805, str)));
        }
        arrayList2.add(new ra3(3, false));
        ua3 ua3Var = this.i3;
        if (ua3Var != null) {
            if (z) {
                ua3Var.E(arrayList, arrayList2);
            } else {
                ua3Var.f();
            }
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
