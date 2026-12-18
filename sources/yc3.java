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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yc3 extends bn9 {
    public static final /* synthetic */ int B3 = 0;
    public final /* synthetic */ bd3 A3;
    public boolean j3;
    public int k3;
    public final ug6 l3;
    public final wc3 m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final float[] p3;
    public final int[] q3;
    public final ArrayList r3;
    public xc3[] s3;
    public xc3[] t3;
    public final boolean[] u3;
    public long v3;
    public long w3;
    public long x3;
    public boolean y3;
    public vc3 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc3(bd3 bd3Var, Activity activity) {
        super(activity, null);
        b95 b95Var;
        this.A3 = bd3Var;
        this.j3 = false;
        this.k3 = 0;
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new float[7];
        this.q3 = new int[7];
        this.r3 = new ArrayList();
        this.u3 = new boolean[7];
        b95Var = ((e) bd3Var).glassEngine;
        b95Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        ug6 ug6Var = new ug6();
        this.l3 = ug6Var;
        setLayoutManager(ug6Var);
        wc3 wc3Var = new wc3(this, (byte) 0);
        this.m3 = wc3Var;
        setAdapter(wc3Var);
        y1();
        setOnItemClickListener(new t(this, (byte) 19));
        pg3 pg3Var = new pg3();
        pg3Var.n(220L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        setItemAnimator(pg3Var);
        zh0.i(this, bd3Var.h, bd3Var.n, cm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long G1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.k3;
        bd3 bd3Var = this.A3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) bd3Var).currentAccount;
            return rjb.c(i2).d(this.k3 - 1, i);
        }
        i3 = ((e) bd3Var).currentAccount;
        long d = rjb.c(i3).d(0, i);
        i4 = ((e) bd3Var).currentAccount;
        long d2 = rjb.c(i4).d(1, i) + d;
        i5 = ((e) bd3Var).currentAccount;
        return rjb.c(i5).d(2, i) + d2;
    }

    public final long H1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.k3;
        bd3 bd3Var = this.A3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) bd3Var).currentAccount;
            return rjb.c(i).h[this.k3 - 1];
        }
        i2 = ((e) bd3Var).currentAccount;
        long j = rjb.c(i2).h[0];
        i3 = ((e) bd3Var).currentAccount;
        long j2 = rjb.c(i3).h[1];
        i4 = ((e) bd3Var).currentAccount;
        long[] jArr = {j, j2, rjb.c(i4).h[2]};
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
        int i6 = this.k3;
        bd3 bd3Var = this.A3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) bd3Var).currentAccount;
            return rjb.c(i2).e(this.k3 - 1, i);
        }
        i3 = ((e) bd3Var).currentAccount;
        long e = rjb.c(i3).e(0, i);
        i4 = ((e) bd3Var).currentAccount;
        long e2 = rjb.c(i4).e(1, i) + e;
        i5 = ((e) bd3Var).currentAccount;
        return rjb.c(i5).e(2, i) + e2;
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
        this.v3 = G1(6) + I1(6);
        this.w3 = G1(6);
        this.x3 = I1(6);
        if (this.s3 == null) {
            this.s3 = new xc3[7];
        }
        if (this.t3 == null) {
            this.t3 = new xc3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = bd3.y;
            int length = iArr.length;
            float[] fArr = this.p3;
            if (i14 >= length) {
                Arrays.sort(this.s3, new a43((byte) 3));
                cm.d3(fArr, this.q3);
                Arrays.fill(this.u3, true);
                return;
            }
            int i15 = iArr[i14];
            long G1 = G1(i15) + I1(i15);
            xc3[] xc3VarArr = this.t3;
            xc3[] xc3VarArr2 = this.s3;
            long G12 = G1(iArr[i14]);
            long I1 = I1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.k3;
            bd3 bd3Var = this.A3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) bd3Var).currentAccount;
                    int i18 = rjb.c(i11).f[0][i16];
                    i12 = ((e) bd3Var).currentAccount;
                    int i19 = rjb.c(i12).f[1][i16] + i18;
                    i13 = ((e) bd3Var).currentAccount;
                    i3 = rjb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.k3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) bd3Var).currentAccount;
                        i7 = rjb.c(i6).e[this.k3 - 1][i4];
                    } else {
                        i8 = ((e) bd3Var).currentAccount;
                        int i20 = rjb.c(i8).e[0][i4];
                        i9 = ((e) bd3Var).currentAccount;
                        int i21 = rjb.c(i9).e[1][i4] + i20;
                        i10 = ((e) bd3Var).currentAccount;
                        i7 = rjb.c(i10).e[2][i4] + i21;
                    }
                    xc3 xc3Var = new xc3();
                    xc3Var.d = i14;
                    xc3Var.c = G1;
                    xc3Var.b = true;
                    xc3Var.e = G12;
                    xc3Var.g = i3;
                    xc3Var.f = I1;
                    xc3Var.h = i7;
                    xc3VarArr2[i14] = xc3Var;
                    xc3VarArr[i14] = xc3Var;
                    fArr[i14] = G1 / this.v3;
                    i14++;
                }
            }
            i2 = ((e) bd3Var).currentAccount;
            i3 = rjb.c(i2).f[this.k3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.k3;
            if (i5 != 1) {
            }
            i6 = ((e) bd3Var).currentAccount;
            i7 = rjb.c(i6).e[this.k3 - 1][i4];
            xc3 xc3Var2 = new xc3();
            xc3Var2.d = i14;
            xc3Var2.c = G1;
            xc3Var2.b = true;
            xc3Var2.e = G12;
            xc3Var2.g = i3;
            xc3Var2.f = I1;
            xc3Var2.h = i7;
            xc3VarArr2[i14] = xc3Var2;
            xc3VarArr[i14] = xc3Var2;
            fArr[i14] = G1 / this.v3;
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
        ArrayList arrayList = this.n3;
        arrayList.clear();
        ArrayList arrayList2 = this.o3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new tc3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.v3 > 0 ? on6.a0(null, null, 2131742227, on6.D0().y0().format(H1())) : on6.a0(null, null, 2131747799, on6.D0().y0().format(H1()));
        arrayList2.add(new tc3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            xc3[] xc3VarArr = this.s3;
            if (i5 >= xc3VarArr.length) {
                break;
            }
            xc3 xc3Var = xc3VarArr[i5];
            long j2 = j;
            long j3 = xc3Var.c;
            int i6 = xc3Var.d;
            if (this.y3) {
                c = 2;
            } else {
                c = 2;
                if (!this.r3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.q3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new wqc(cm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new sc3(), 0, spannableString3.length(), 33);
                        int i8 = bd3.w[i6];
                        int[] iArr = bd3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = on6.M0(bd3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = on6.M0(bd3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new tc3(i5, i8, i9, i10, concat, cm.j0(j3, false, false)));
                    }
                    i5++;
                    j = j2;
                }
            }
            z2 = true;
            if (j3 <= j2) {
            }
            int i72 = this.q3[i6];
            SpannableString spannableString32 = new SpannableString(i72 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i72)));
            spannableString32.setSpan(new wqc(cm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new sc3(), 0, spannableString32.length(), 33);
            int i82 = bd3.w[i6];
            int[] iArr2 = bd3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new tc3(i5, i82, i92, i102, concat, cm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = j6c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f6c f6cVar = this.r2;
            m7c.x(this, mutate, i11, f6cVar, mode);
            mutate.setBounds(0, cm.M(2.0f), cm.M(16.0f), cm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            m7c.x(this, mutate2, i11, f6cVar, mode);
            mutate2.setBounds(0, cm.M(2.0f), cm.M(16.0f), cm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((tc3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.u3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    xc3 xc3Var2 = this.s3[i13];
                    int[] iArr3 = bd3.y;
                    int i14 = xc3Var2.d;
                    int i15 = xc3Var2.g;
                    int i16 = xc3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = xc3Var2.f;
                    spannableString = spannableString4;
                    long j6 = xc3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, tc3.b(on6.H(',', "OutgoingCallsCount", i16), cm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, tc3.b(on6.H(',', "IncomingCallsCount", i15), cm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, tc3.b(TextUtils.concat(spannableString, " ", cm.V2(on6.H(',', "FilesSentCount", i16))), cm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, tc3.b(TextUtils.concat(spannableString2, " ", cm.V2(on6.H(',', "FilesReceivedCount", i15))), cm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, tc3.b(TextUtils.concat(spannableString, " ", on6.M0(2131752626, null)), cm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, tc3.b(TextUtils.concat(spannableString2, " ", on6.M0(2131752627, null)), cm.j0(j6, false, false)));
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
            if (!this.y3) {
                arrayList2.add(new tc3(3, on6.M0(2131751634, null).concat("\n")));
            }
        }
        if (!this.y3) {
            arrayList2.add(new tc3(4, on6.M0(2131743493, null)));
            arrayList2.add(new tc3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, on6.M0(2131752626, null), cm.j0(this.x3, false, false)));
            arrayList2.add(new tc3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, on6.M0(2131752627, null), cm.j0(this.w3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new tc3(3, a0));
        }
        if (this.k3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new tc3(i, false));
            }
            arrayList2.add(new tc3(-2, R.drawable.msg_download_settings, -11565578, -13276952, on6.M0(2131753757, null), null));
            int i18 = this.k3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = on6.M0(2131753754, null);
                } else {
                    str = null;
                    M0 = on6.M0(2131753755, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = on6.M0(2131753756, null);
            }
            arrayList2.add(new tc3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new tc3(5, on6.M0(2131745694, str)));
        }
        arrayList2.add(new tc3(3, false));
        wc3 wc3Var = this.m3;
        if (wc3Var != null) {
            if (z) {
                wc3Var.E(arrayList, arrayList2);
            } else {
                wc3Var.f();
            }
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
