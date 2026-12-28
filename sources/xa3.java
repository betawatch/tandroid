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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xa3 extends kf9 {
    public static final /* synthetic */ int A3 = 0;
    public boolean i3;
    public int j3;
    public final tb6 k3;
    public final va3 l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final float[] o3;
    public final int[] p3;
    public final ArrayList q3;
    public wa3[] r3;
    public wa3[] s3;
    public final boolean[] t3;
    public long u3;
    public long v3;
    public long w3;
    public boolean x3;
    public ua3 y3;
    public final /* synthetic */ ab3 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa3(ab3 ab3Var, Activity activity) {
        super(activity, null);
        c65 c65Var;
        this.z3 = ab3Var;
        this.i3 = false;
        this.j3 = 0;
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new float[7];
        this.p3 = new int[7];
        this.q3 = new ArrayList();
        this.t3 = new boolean[7];
        c65Var = ((e) ab3Var).glassEngine;
        c65Var.b(this);
        setClipToPadding(false);
        setCaptureSectionsDecoratorAllowed(true);
        tb6 tb6Var = new tb6();
        this.k3 = tb6Var;
        setLayoutManager(tb6Var);
        va3 va3Var = new va3(this, (byte) 0);
        this.l3 = va3Var;
        setAdapter(va3Var);
        z1();
        setOnItemClickListener(new t(this, (byte) 20));
        qe3 qe3Var = new qe3();
        qe3Var.n(220L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        setItemAnimator(qe3Var);
        di0.i(this, ab3Var.h, ab3Var.n, nm.M(42.0f) + a.getCurrentActionBarHeight(), 0);
    }

    public final long I1(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.j3;
        ab3 ab3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ab3Var).currentAccount;
            return bab.c(i2).d(this.j3 - 1, i);
        }
        i3 = ((e) ab3Var).currentAccount;
        long d = bab.c(i3).d(0, i);
        i4 = ((e) ab3Var).currentAccount;
        long d2 = bab.c(i4).d(1, i) + d;
        i5 = ((e) ab3Var).currentAccount;
        return bab.c(i5).d(2, i) + d2;
    }

    public final long J1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.j3;
        ab3 ab3Var = this.z3;
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            i = ((e) ab3Var).currentAccount;
            return bab.c(i).h[this.j3 - 1];
        }
        i2 = ((e) ab3Var).currentAccount;
        long j = bab.c(i2).h[0];
        i3 = ((e) ab3Var).currentAccount;
        long j2 = bab.c(i3).h[1];
        i4 = ((e) ab3Var).currentAccount;
        long[] jArr = {j, j2, bab.c(i4).h[2]};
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
        ab3 ab3Var = this.z3;
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            i2 = ((e) ab3Var).currentAccount;
            return bab.c(i2).e(this.j3 - 1, i);
        }
        i3 = ((e) ab3Var).currentAccount;
        long e = bab.c(i3).e(0, i);
        i4 = ((e) ab3Var).currentAccount;
        long e2 = bab.c(i4).e(1, i) + e;
        i5 = ((e) ab3Var).currentAccount;
        return bab.c(i5).e(2, i) + e2;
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
            this.r3 = new wa3[7];
        }
        if (this.s3 == null) {
            this.s3 = new wa3[7];
        }
        int i14 = 0;
        while (true) {
            int[] iArr = ab3.y;
            int length = iArr.length;
            float[] fArr = this.o3;
            if (i14 >= length) {
                Arrays.sort(this.r3, new a23((byte) 3));
                nm.f3(fArr, this.p3);
                Arrays.fill(this.t3, true);
                return;
            }
            int i15 = iArr[i14];
            long I1 = I1(i15) + K1(i15);
            wa3[] wa3VarArr = this.s3;
            wa3[] wa3VarArr2 = this.r3;
            long I12 = I1(iArr[i14]);
            long K1 = K1(iArr[i14]);
            int i16 = iArr[i14];
            int i17 = this.j3;
            ab3 ab3Var = this.z3;
            if (i17 == 1 || i17 == 2) {
                i = 2;
            } else {
                i = 2;
                if (i17 != 3) {
                    i11 = ((e) ab3Var).currentAccount;
                    int i18 = bab.c(i11).f[0][i16];
                    i12 = ((e) ab3Var).currentAccount;
                    int i19 = bab.c(i12).f[1][i16] + i18;
                    i13 = ((e) ab3Var).currentAccount;
                    i3 = bab.c(i13).f[2][i16] + i19;
                    i4 = iArr[i14];
                    i5 = this.j3;
                    if (i5 != 1 || i5 == i || i5 == 3) {
                        i6 = ((e) ab3Var).currentAccount;
                        i7 = bab.c(i6).e[this.j3 - 1][i4];
                    } else {
                        i8 = ((e) ab3Var).currentAccount;
                        int i20 = bab.c(i8).e[0][i4];
                        i9 = ((e) ab3Var).currentAccount;
                        int i21 = bab.c(i9).e[1][i4] + i20;
                        i10 = ((e) ab3Var).currentAccount;
                        i7 = bab.c(i10).e[2][i4] + i21;
                    }
                    wa3 wa3Var = new wa3();
                    wa3Var.d = i14;
                    wa3Var.c = I1;
                    wa3Var.b = true;
                    wa3Var.e = I12;
                    wa3Var.g = i3;
                    wa3Var.f = K1;
                    wa3Var.h = i7;
                    wa3VarArr2[i14] = wa3Var;
                    wa3VarArr[i14] = wa3Var;
                    fArr[i14] = I1 / this.u3;
                    i14++;
                }
            }
            i2 = ((e) ab3Var).currentAccount;
            i3 = bab.c(i2).f[this.j3 - 1][i16];
            i4 = iArr[i14];
            i5 = this.j3;
            if (i5 != 1) {
            }
            i6 = ((e) ab3Var).currentAccount;
            i7 = bab.c(i6).e[this.j3 - 1][i4];
            wa3 wa3Var2 = new wa3();
            wa3Var2.d = i14;
            wa3Var2.c = I1;
            wa3Var2.b = true;
            wa3Var2.e = I12;
            wa3Var2.g = i3;
            wa3Var2.f = K1;
            wa3Var2.h = i7;
            wa3VarArr2[i14] = wa3Var2;
            wa3VarArr[i14] = wa3Var2;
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
        arrayList2.add(new sa3(0, false));
        long j = 0;
        int i4 = 1;
        String a0 = this.u3 > 0 ? ki6.a0(null, null, 2131742154, ki6.D0().y0().format(J1())) : ki6.a0(null, null, 2131747758, ki6.D0().y0().format(J1()));
        arrayList2.add(new sa3(1, a0));
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        while (true) {
            wa3[] wa3VarArr = this.r3;
            if (i5 >= wa3VarArr.length) {
                break;
            }
            wa3 wa3Var = wa3VarArr[i5];
            long j2 = j;
            long j3 = wa3Var.c;
            int i6 = wa3Var.d;
            if (this.x3) {
                c = 2;
            } else {
                c = 2;
                if (!this.q3.contains(Integer.valueOf(i6))) {
                    z2 = false;
                    if (j3 <= j2 || z2) {
                        int i7 = this.p3[i6];
                        SpannableString spannableString3 = new SpannableString(i7 > 0 ? String.format("<%d%%", 1) : String.format("%d%%", Integer.valueOf(i7)));
                        spannableString3.setSpan(new a3f(nm.o()), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString3.length(), 33);
                        spannableString3.setSpan(new ra3(), 0, spannableString3.length(), 33);
                        int i8 = ab3.w[i6];
                        int[] iArr = ab3.r[i6];
                        int i9 = iArr[0];
                        int i10 = iArr[1];
                        if (j3 != j2) {
                            concat = ki6.M0(ab3.x[i6], null);
                        } else {
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = ki6.M0(ab3.x[i6], null);
                            charSequenceArr[1] = "  ";
                            charSequenceArr[c] = spannableString3;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        arrayList3.add(new sa3(i5, i8, i9, i10, concat, nm.j0(j3, false, false)));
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
            spannableString32.setSpan(new a3f(nm.o()), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new RelativeSizeSpan(0.8f), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new ra3(), 0, spannableString32.length(), 33);
            int i82 = ab3.w[i6];
            int[] iArr2 = ab3.r[i6];
            int i92 = iArr2[0];
            int i102 = iArr2[1];
            if (j3 != j2) {
            }
            arrayList3.add(new sa3(i5, i82, i92, i102, concat, nm.j0(j3, false, false)));
            i5++;
            j = j2;
        }
        long j4 = j;
        if (!arrayList3.isEmpty()) {
            SpannableString spannableString4 = new SpannableString("^");
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_upload).mutate();
            int i11 = aje.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            wie wieVar = this.r2;
            cke.x(this, mutate, i11, wieVar, mode);
            mutate.setBounds(0, nm.M(2.0f), nm.M(16.0f), nm.M(18.0f));
            spannableString4.setSpan(new ImageSpan(mutate, 2), 0, 1, 33);
            SpannableString spannableString5 = new SpannableString("v");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_mini_download).mutate();
            cke.x(this, mutate2, i11, wieVar, mode);
            mutate2.setBounds(0, nm.M(2.0f), nm.M(16.0f), nm.M(18.0f));
            spannableString5.setSpan(new ImageSpan(mutate2, 2), 0, 1, 33);
            int i12 = 0;
            while (i12 < arrayList3.size()) {
                int i13 = ((sa3) arrayList3.get(i12)).h;
                if (i13 < 0 || this.t3[i13]) {
                    spannableString = spannableString4;
                    i3 = i4;
                    spannableString2 = spannableString5;
                } else {
                    wa3 wa3Var2 = this.r3[i13];
                    int[] iArr3 = ab3.y;
                    int i14 = wa3Var2.d;
                    int i15 = wa3Var2.g;
                    int i16 = wa3Var2.h;
                    spannableString2 = spannableString5;
                    long j5 = wa3Var2.f;
                    spannableString = spannableString4;
                    long j6 = wa3Var2.e;
                    int i17 = iArr3[i14];
                    if (i17 == 0) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, sa3.b(ki6.H(',', "OutgoingCallsCount", i16), nm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, sa3.b(ki6.H(',', "IncomingCallsCount", i15), nm.j0(j6, false, false)));
                        }
                    } else if (i17 != 1) {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, sa3.b(TextUtils.concat(spannableString, " ", nm.X2(ki6.H(',', "FilesSentCount", i16))), nm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            arrayList3.add(i12, sa3.b(TextUtils.concat(spannableString2, " ", nm.X2(ki6.H(',', "FilesReceivedCount", i15))), nm.j0(j6, false, false)));
                        }
                    } else {
                        if (j5 > j4 || i16 > 0) {
                            i12++;
                            arrayList3.add(i12, sa3.b(TextUtils.concat(spannableString, " ", ki6.M0(2131752594, null)), nm.j0(j5, false, false)));
                        }
                        if (j6 > j4 || i15 > 0) {
                            i12++;
                            i3 = 1;
                            arrayList3.add(i12, sa3.b(TextUtils.concat(spannableString2, " ", ki6.M0(2131752595, null)), nm.j0(j6, false, false)));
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
                arrayList2.add(new sa3(3, ki6.M0(2131751598, null).concat("\n")));
            }
        }
        if (!this.x3) {
            arrayList2.add(new sa3(4, ki6.M0(2131743420, null)));
            arrayList2.add(new sa3(-1, R.drawable.msg_filled_data_sent, -11565578, -13276952, ki6.M0(2131752594, null), nm.j0(this.w3, false, false)));
            arrayList2.add(new sa3(-1, R.drawable.msg_filled_data_received, -11154873, -14175180, ki6.M0(2131752595, null), nm.j0(this.v3, false, false)));
        }
        if (arrayList3.isEmpty()) {
            i = 3;
        } else {
            i = 3;
            arrayList2.add(new sa3(3, a0));
        }
        if (this.j3 != 0) {
            if (arrayList3.isEmpty()) {
                arrayList2.add(new sa3(i, false));
            }
            arrayList2.add(new sa3(-2, R.drawable.msg_download_settings, -11565578, -13276952, ki6.M0(2131753725, null), null));
            int i18 = this.j3;
            if (i18 != 1) {
                i2 = 3;
                if (i18 != 3) {
                    str = null;
                    M0 = ki6.M0(2131753722, null);
                } else {
                    str = null;
                    M0 = ki6.M0(2131753723, null);
                }
            } else {
                str = null;
                i2 = 3;
                M0 = ki6.M0(2131753724, null);
            }
            arrayList2.add(new sa3(i2, M0));
        } else {
            str = null;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new sa3(5, ki6.M0(2131745652, str)));
        }
        arrayList2.add(new sa3(3, false));
        va3 va3Var = this.l3;
        if (va3Var != null) {
            if (z) {
                va3Var.E(arrayList, arrayList2);
            } else {
                va3Var.f();
            }
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
