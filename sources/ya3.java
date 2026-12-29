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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ya3 extends ch9 {
    public static final /* synthetic */ int A3 = 0;
    public boolean i3;
    public int j3;
    public final xb6 k3;
    public final wa3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public xa3[] r3;
    public xa3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public va3 y3;
    public final /* synthetic */ bb3 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya3(bb3 bb3Var, Activity activity) {
        super(activity, null);
        d65 d65Var;
        this.z3 = bb3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        d65Var = ((e) bb3Var).glassEngine;
        d65Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        xb6 xb6Var = new xb6();
        this.k3 = xb6Var;
        setLayoutManager(xb6Var);
        wa3 wa3Var = new wa3(this, (byte) 0);
        this.l3 = wa3Var;
        setAdapter(wa3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        re3 re3Var = new re3();
        re3Var.n(220L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        setItemAnimator(re3Var);
        di0.i(this, bb3Var.h, bb3Var.n, nm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        bb3 bb3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) bb3Var).currentAccount;
            return ubb.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) bb3Var).currentAccount;
        long d = ubb.c(i3).d(0, i);
        i4 = ((e) bb3Var).currentAccount;
        long d2 = ubb.c(i4).d(1, i) + d;
        i5 = ((e) bb3Var).currentAccount;
        return ubb.c(i5).d(2, i) + d2;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        bb3 bb3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) bb3Var).currentAccount;
            return ubb.c(i).h[this.j3 - 1];
        }
        i2 = ((e) bb3Var).currentAccount;
        long j = ubb.c(i2).h[0];
        i3 = ((e) bb3Var).currentAccount;
        long j2 = ubb.c(i3).h[1];
        i4 = ((e) bb3Var).currentAccount;
        long[] jArr = {j, j2, ubb.c(i4).h[2]};
        long j3 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < 3; i6++) {
            long j4 = jArr[i6];
            if (j3 > j4) {
                j3 = j4;
            }
        }
        return j3;
    }

    public final long K1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        bb3 bb3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) bb3Var).currentAccount;
            return ubb.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) bb3Var).currentAccount;
        long e = ubb.c(i3).e(0, i);
        i4 = ((e) bb3Var).currentAccount;
        long e2 = ubb.c(i4).e(1, i) + e;
        i5 = ((e) bb3Var).currentAccount;
        return ubb.c(i5).e(2, i) + e2;
    }

    public final void L1() {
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
        this.u3 = I1(6) + K1(6);
        this.v3 = I1(6);
        this.w3 = K1(6);
        if (this.r3 == null) {
            this.r3 = new xa3[7];
        }
        if (this.s3 == null) {
            this.s3 = new xa3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = bb3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 >= length) {
                Arrays.sort(this.r3, new b23((byte) 3));
                nm.f3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
            int i15 = iArr[i14];
            long I1 = I1(i15) + K1(i15);
            xa3[] xa3VarArr = this.s3;
            xa3[] xa3VarArr2 = this.r3;
            long I12 = I1(iArr[i14]);
            long K1 = K1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.j3;
            bb3 bb3Var = this.z3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) bb3Var).currentAccount;
                    int i18 = ubb.c(i11).f[0][i16];
                    i12 = ((e) bb3Var).currentAccount;
                    int i19 = ubb.c(i12).f[1][i16] + i18;
                    i13 = ((e) bb3Var).currentAccount;
                    i3 = ubb.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.j3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) bb3Var).currentAccount;
                        i7 = ubb.c(i6).e[this.j3 - 1][i4];
                    } else {
                        i8 = ((e) bb3Var).currentAccount;
                        int i20 = ubb.c(i8).e[0][i4];
                        i9 = ((e) bb3Var).currentAccount;
                        int i21 = ubb.c(i9).e[1][i4] + i20;
                        i10 = ((e) bb3Var).currentAccount;
                        i7 = ubb.c(i10).e[2][i4] + i21;
                    }
                    xa3 xa3Var = new xa3();
                    xa3Var.d = i14;
                    xa3Var.c = I1;
                    xa3Var.b = true;
                    xa3Var.e = I12;
                    xa3Var.g = i3;
                    xa3Var.f = K1;
                    xa3Var.h = i7;
                    xa3VarArr2[i14] = xa3Var;
                    xa3VarArr[i14] = xa3Var;
                    fArr[i14] = I1 / this.u3;
                    i14++;
                }
            }
            i2 = ((e) bb3Var).currentAccount;
            i3 = ubb.c(i2).f[this.j3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.j3;
            if (i5 != 1) {
            }
            i6 = ((e) bb3Var).currentAccount;
            i7 = ubb.c(i6).e[this.j3 - 1][i4];
            xa3 xa3Var2 = new xa3();
            xa3Var2.d = i14;
            xa3Var2.c = I1;
            xa3Var2.b = true;
            xa3Var2.e = I12;
            xa3Var2.g = i3;
            xa3Var2.f = K1;
            xa3Var2.h = i7;
            xa3VarArr2[i14] = xa3Var2;
            xa3VarArr[i14] = xa3Var2;
            fArr[i14] = I1 / this.u3;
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
    public final void M1(boolean z) {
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
        ArrayList arrayList = this.m3;
        arrayList.clear();
        ArrayList arrayList2 = this.n3;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ta3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.u3 > 0 ? fj6.a0(null, null, 2131742119, fj6.D0().y0().format(J1())) : fj6.a0(null, null, 2131747725, fj6.D0().y0().format(J1()));
        arrayList2.add(new ta3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            xa3[] xa3VarArr = this.r3;
            if (i5 >= xa3VarArr.length) {
                break;
            }
            xa3 xa3Var = xa3VarArr[i5];
            long j2 = j;
            long j3 = xa3Var.c;
            int i6 = xa3Var.d;
            if (this.x3) {
                c = 2;
            } else {
                c = 2;
                if (!this.q3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.p3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new s6f(nm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new sa3(), 0, spannableString3.length(), 33);
                        int i8 = bb3.w[i6];
                        int[] iArr = bb3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = fj6.M0(bb3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = fj6.M0(bb3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new ta3(i5, i8, i9, i10, concat, nm.j0(j3, false, false)));
                    }
                    i5++;
                    j = j2;
                }
            }
            z2 = true;
            if (j3 <= j2) {
            }
            int i72 = this.p3[i6];
            SpannableString spannableString32 = new SpannableString(i72 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i72)));
            spannableString32.setSpan(new s6f(nm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new sa3(), 0, spannableString32.length(), 33);
            int i82 = bb3.w[i6];
            int[] iArr2 = bb3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new ta3(i5, i82, i92, i102, concat, nm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = yle.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ule uleVar = this.r2;
            ane.x(this, mutate, i11, uleVar, mode);
            mutate.setBounds(0, nm.M(2.0f), nm.M(16.0f), nm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            ane.x(this, mutate2, i11, uleVar, mode);
            mutate2.setBounds(0, nm.M(2.0f), nm.M(16.0f), nm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((ta3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.t3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    xa3 xa3Var2 = this.r3[i13];
                    int[] iArr3 = bb3.y;
                    int i14 = xa3Var2.d;
                    int i15 = xa3Var2.g;
                    int i16 = xa3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = xa3Var2.f;
                    spannableString = spannableString4;
                    long j6 = xa3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ta3.b(fj6.H(',', "OutgoingCallsCount", i16), nm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, ta3.b(fj6.H(',', "IncomingCallsCount", i15), nm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ta3.b(TextUtils.concat(spannableString, " ", nm.X2(fj6.H(',', "FilesSentCount", i16))), nm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, ta3.b(TextUtils.concat(spannableString2, " ", nm.X2(fj6.H(',', "FilesReceivedCount", i15))), nm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, ta3.b(TextUtils.concat(spannableString, " ", fj6.M0(2131752594, null)), nm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, ta3.b(TextUtils.concat(spannableString2, " ", fj6.M0(2131752595, null)), nm.j0(j6, false, false)));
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
            if (!this.x3) {
                arrayList2.add(new ta3(3, fj6.M0(2131751598, null).concat("\n")));
            }
        }
        if (!this.x3) {
            arrayList2.add(new ta3(4, fj6.M0(2131743386, null)));
            arrayList2.add(new ta3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, fj6.M0(2131752594, null), nm.j0(this.w3, false, false)));
            arrayList2.add(new ta3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, fj6.M0(2131752595, null), nm.j0(this.v3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new ta3(3, a0));
        }
        if (this.j3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new ta3(i, false));
            }
            arrayList2.add(new ta3(-2, R.drawable.msg_download_settings, -11565578, -13276952, fj6.M0(2131753725, null), null));
            int i18 = this.j3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = fj6.M0(2131753722, null);
                } else {
                    str = null;
                    M0 = fj6.M0(2131753723, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = fj6.M0(2131753724, null);
            }
            arrayList2.add(new ta3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new ta3(5, fj6.M0(2131745619, str)));
        }
        arrayList2.add(new ta3(3, false));
        wa3 wa3Var = this.l3;
        if (wa3Var != null) {
            if (z) {
                wa3Var.E(arrayList, arrayList2);
            } else {
                wa3Var.f();
            }
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
