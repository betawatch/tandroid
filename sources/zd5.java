// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zd5 extends ViewGroup {
    public final yd5 E;
    public float F;
    public long G;
    public long H;
    public int[] I;
    public final lv3 J;
    public final /* synthetic */ ce5 K;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final TextView d;
    public final ImageView e;
    public final ca1 f;
    public final int h;
    public float n;
    public float r;
    public ValueAnimator s;
    public boolean w;
    public long x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd5(ce5 ce5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.K = ce5Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.h = gl.M(2.0f);
        this.r = 1.0f;
        this.E = new yd5(this, (byte) 1);
        this.J = new lv3(this, (byte) 14);
        setBackgroundColor(-16777216);
        setChildrenDrawingOrderEnabled(true);
        this.n = ce5Var.c;
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(etb.K(gl.M(28.0f), 1711276032));
        addView(imageView);
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1275068417);
        textView.setTextSize(1, 11.0f);
        textView.setSingleLine();
        textView.setGravity(1);
        textView.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView.setVisibility(8);
        addView(textView);
        ca1 ca1Var = new ca1(launchActivity);
        this.f = ca1Var;
        addView(ca1Var);
    }

    public final void a() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            be5 be5Var = (be5) obj;
            be5Var.a();
            removeView(be5Var);
        }
        arrayList.clear();
        this.I = null;
    }

    public final boolean b() {
        Activity X = gl.X(getContext());
        return X != null && gl.G1(X) && SystemClock.elapsedRealtime() - this.x > 1000;
    }

    public final void c(be5 be5Var, int i, int i2) {
        float[] fArr = be5Var.P;
        float f = this.r;
        for (int i3 = 0; i3 < 4; i3++) {
            float f2 = be5Var.N[i3];
            fArr[i3] = nf4.A(be5Var.O[i3], f2, f, f2);
        }
        float f3 = this.h / 2.0f;
        float f4 = fArr[0];
        float f5 = i;
        int round = Math.round((f4 * f5) + (f4 > 0.001f ? f3 : 0.0f));
        float f6 = fArr[1];
        float f7 = i2;
        int round2 = Math.round((f6 * f7) + (f6 > 0.001f ? f3 : 0.0f));
        float f8 = fArr[2];
        int round3 = Math.round((f5 * f8) - (f8 < 0.999f ? f3 : 0.0f));
        float f9 = fArr[3];
        float f10 = f7 * f9;
        if (f9 >= 0.999f) {
            f3 = 0.0f;
        }
        int round4 = Math.round(f10 - f3);
        int max = Math.max(1, round3 - round);
        int max2 = Math.max(1, round4 - round2);
        if (be5Var.getMeasuredWidth() != max || be5Var.getMeasuredHeight() != max2 || be5Var.isLayoutRequested()) {
            be5Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(max2, TLObject.FLAG_30));
        }
        be5Var.layout(round, round2, max + round, max2 + round2);
        float f11 = this.r;
        float f12 = be5Var.Q;
        float f13 = ((be5Var.R - f12) * f11) + f12;
        be5Var.setAlpha(f13);
        float f14 = (f13 * 0.2f) + 0.8f;
        be5Var.setScaleX(f14);
        be5Var.setScaleY(f14);
    }

    public final void d() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c((be5) obj, width, height);
        }
        ArrayList arrayList2 = this.a;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            c((be5) obj2, width, height);
        }
        invalidate();
    }

    public final boolean e(int i, int i2) {
        return Math.abs(Math.log((double) ((((float) i) / ((float) i2)) / this.n))) < 0.06d;
    }

    public final void f(boolean z) {
        boolean z2;
        int i;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int[] iArr = new int[size];
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            be5 be5Var = (be5) arrayList.get(i2);
            float f = be5Var.K;
            fArr[i2] = f;
            zd2 zd2Var = be5Var.b;
            fArr2[i2] = (zd2Var == null || !zd2Var.b) ? 1.0f : 2.0f;
            boolean z4 = be5Var.M;
            iArr[i2] = z4 ? i2 : -1;
            z3 |= z4 && be5Var.L <= 0.0f && f > 0.0f;
        }
        rk7 a = a0f.a(fArr, fArr2, 0.45f, 2.35f, iArr, z3 ? 0.0f : this.n);
        int width = getWidth();
        int height = getHeight();
        float f2 = 0.001f;
        if (Math.abs(a.a - this.n) > 0.001f || width <= 0 || height <= 0 || e(width, height) || !b()) {
            z2 = false;
        } else {
            float f3 = width / height;
            a = a0f.a(fArr, fArr2, f3, f3, iArr, 0.0f);
            z2 = true;
        }
        this.F = a.a;
        if (r11.a) {
            StringBuilder sb = new StringBuilder("group call pip: mosaic ");
            sb.append(Arrays.toString(fArr));
            sb.append(z2 ? " in the window" : "");
            sb.append(" -> ");
            sb.append(a);
            zd4.b(sb.toString());
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            i = 4;
            if (i3 >= size2) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            be5 be5Var2 = (be5) obj;
            float f4 = this.r;
            float f5 = f2;
            float[] fArr3 = be5Var2.N;
            for (int i4 = 0; i4 < 4; i4++) {
                float f6 = fArr3[i4];
                fArr3[i4] = nf4.A(be5Var2.O[i4], f6, f4, f6);
            }
            float f7 = be5Var2.Q;
            be5Var2.Q = nf4.A(be5Var2.R, f7, f4, f7);
            f2 = f5;
        }
        float f8 = f2;
        ArrayList arrayList2 = this.b;
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            be5 be5Var3 = (be5) obj2;
            float f9 = this.r;
            float[] fArr4 = be5Var3.N;
            float[] fArr5 = be5Var3.O;
            int i6 = 0;
            while (i6 < i) {
                float f10 = fArr4[i6];
                fArr4[i6] = nf4.A(fArr5[i6], f10, f9, f10);
                i6++;
                i = 4;
            }
            float f11 = be5Var3.Q;
            be5Var3.Q = nf4.A(be5Var3.R, f11, f9, f11);
            System.arraycopy(be5Var3.N, 0, fArr5, 0, 4);
            be5Var3.R = 0.0f;
            i = 4;
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            be5 be5Var4 = (be5) arrayList.get(i7);
            System.arraycopy(a.b, i7 << 2, be5Var4.O, 0, 4);
            be5Var4.R = 1.0f;
            be5Var4.L = fArr[i7];
            if (!be5Var4.M || !z) {
                System.arraycopy(be5Var4.O, 0, be5Var4.N, 0, 4);
                be5Var4.Q = z ? 0.0f : 1.0f;
                be5Var4.M = true;
            }
        }
        for (int i8 : a.c) {
            arrayList3.add((be5) arrayList.get(i8));
        }
        arrayList.clear();
        arrayList.addAll(arrayList3);
        this.I = null;
        boolean z5 = !z2 && Math.abs(a.a - this.n) > f8;
        if (z5) {
            this.n = a.a;
            cj8 cj8Var = this.K.a;
            if (cj8Var != null) {
                cj8Var.e();
            }
        }
        j();
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.s.cancel();
            this.s = null;
        }
        this.y = false;
        yd5 yd5Var = this.E;
        gl.r(yd5Var);
        if (z) {
            this.r = 0.0f;
            if (!z5 || getWidth() <= 0 || getHeight() <= 0 || e(getWidth(), getHeight())) {
                g();
            } else {
                this.y = true;
                gl.e3(yd5Var, 500L);
            }
        } else {
            this.r = 1.0f;
            a();
        }
        d();
    }

    public final void g() {
        this.y = false;
        gl.r(this.E);
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.s.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s = ofFloat;
        ofFloat.setDuration(420L);
        this.s.setInterpolator(q53.h);
        this.s.addUpdateListener(new ch4(this, (byte) 12));
        this.s.addListener(new fd5(this, (byte) 1));
        this.s.start();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int[] iArr = this.I;
        if (iArr == null || iArr.length != i) {
            iArr = new int[i];
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                int indexOfChild = indexOfChild((be5) obj);
                if (indexOfChild >= 0 && i3 < i) {
                    iArr[i3] = indexOfChild;
                    i3++;
                }
            }
            ArrayList arrayList2 = this.b;
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                int indexOfChild2 = indexOfChild((be5) obj2);
                if (indexOfChild2 >= 0 && i3 < i) {
                    iArr[i3] = indexOfChild2;
                    i3++;
                }
            }
            ArrayList arrayList3 = this.a;
            int size3 = arrayList3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                int indexOfChild3 = indexOfChild((be5) obj3);
                if (indexOfChild3 >= 0 && i3 < i) {
                    iArr[i3] = indexOfChild3;
                    i3++;
                }
            }
            for (int i7 = 0; i7 < i && i3 < i; i7++) {
                if (!(getChildAt(i7) instanceof be5)) {
                    iArr[i3] = i7;
                    i3++;
                }
            }
            if (i3 != i) {
                for (int i8 = 0; i8 < i; i8++) {
                    iArr[i8] = i8;
                }
            }
            this.I = iArr;
        }
        return iArr[i2];
    }

    public final void h() {
        if (this.w) {
            int i = 0;
            this.w = false;
            gl.r(this.J);
            this.f.b();
            this.y = false;
            gl.r(this.E);
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.s.cancel();
                this.s = null;
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                be5 be5Var = (be5) obj;
                be5Var.a();
                removeView(be5Var);
            }
            ArrayList arrayList2 = this.b;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                be5 be5Var2 = (be5) obj2;
                be5Var2.a();
                removeView(be5Var2);
            }
            ArrayList arrayList3 = this.c;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                be5 be5Var3 = (be5) obj3;
                be5Var3.a();
                removeView(be5Var3);
            }
            arrayList.clear();
            arrayList2.clear();
            arrayList3.clear();
            this.r = 1.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x030a A[EDGE_INSN: B:146:0x030a->B:147:0x030a BREAK  A[LOOP:7: B:130:0x02da->B:141:0x0305], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0217 A[EDGE_INSN: B:72:0x0217->B:73:0x0217 BREAK  A[LOOP:3: B:62:0x01dc->B:69:0x0214], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z) {
        VoIPService voIPService;
        be5 be5Var;
        be5 be5Var2;
        VoIPService voIPService2;
        int i;
        long j;
        int size;
        boolean z2;
        int i2;
        int i3;
        long j2;
        long j3;
        int i4;
        fl6 fl6Var;
        long j4;
        int i5;
        int size2;
        int i6;
        int i7;
        boolean z3;
        long B1;
        boolean z4;
        String str;
        TLRPC.Chat chat;
        zd2 zd2Var;
        long j5;
        float f;
        boolean z5;
        boolean z6;
        if (this.w) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            yd2 yd2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
            if (sharedInstance == null || yd2Var == null) {
                return;
            }
            long selfId = sharedInstance.getSelfId();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            TextView textView = this.d;
            this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
            this.f.c();
            long c = y91.c();
            if (c != this.H) {
                this.H = c;
                cj8 cj8Var = this.K.a;
                if (cj8Var != null) {
                    cj8Var.e();
                }
            }
            int callState = sharedInstance.getCallState();
            if (callState == 5) {
                textView.setText(ue6.M0(2131742892, null));
                textView.setVisibility(0);
            } else if (callState != 3) {
                textView.setText(ue6.M0(2131743058, null));
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList a = ce5.a(selfId, yd2Var);
            int size3 = a.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj = a.get(i8);
                i8++;
                zd2 zd2Var2 = (zd2) obj;
                boolean z7 = zd2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = zd2Var2.a;
                linkedHashMap.put(z7 ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, zd2Var2);
            }
            boolean isEmpty = linkedHashMap.isEmpty();
            boolean z8 = true;
            int size4 = this.a.size() - 1;
            boolean z9 = false;
            while (size4 >= 0) {
                be5 be5Var3 = (be5) this.a.get(size4);
                prc prcVar = be5Var3.c;
                if (!isEmpty ? prcVar == null || linkedHashMap.containsKey(be5Var3.a) : prcVar == null) {
                    z6 = z8;
                } else {
                    this.a.remove(size4);
                    be5Var3.getClass();
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    TLRPC.GroupCallParticipant groupCallParticipant2 = be5Var3.n;
                    if (groupCallParticipant2 == null || sharedInstance3 == null) {
                        z6 = z8;
                    } else {
                        z6 = z8;
                        sharedInstance3.removeExtraRemoteSink(groupCallParticipant2, be5Var3.r, be5Var3.U);
                    }
                    be5Var3.n = null;
                    this.b.add(be5Var3);
                    z9 = z6;
                }
                size4--;
                z8 = z6;
            }
            boolean z10 = z8;
            for (int size5 = this.c.size() - 1; size5 >= 0; size5--) {
                be5 be5Var4 = (be5) this.c.get(size5);
                if (!linkedHashMap.containsKey(be5Var4.a)) {
                    this.c.remove(size5);
                    be5Var4.a();
                    removeView(be5Var4);
                    this.I = null;
                }
            }
            if (!isEmpty) {
                for (zd2 zd2Var3 : linkedHashMap.values()) {
                    boolean z11 = zd2Var3.b;
                    TLRPC.GroupCallParticipant groupCallParticipant3 = zd2Var3.a;
                    String str2 = z11 ? groupCallParticipant3.presentationEndpoint : groupCallParticipant3.videoEndpoint;
                    ArrayList arrayList = this.a;
                    int size6 = arrayList.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size6) {
                            voIPService = sharedInstance;
                            be5Var = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        be5Var = (be5) obj2;
                        voIPService = sharedInstance;
                        if (TextUtils.equals(be5Var.a, str2)) {
                            break;
                        } else {
                            sharedInstance = voIPService;
                        }
                    }
                    if (be5Var == null) {
                        ArrayList arrayList2 = this.c;
                        int size7 = arrayList2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size7) {
                                be5Var2 = null;
                                break;
                            }
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            be5Var2 = (be5) obj3;
                            if (TextUtils.equals(be5Var2.a, str2)) {
                                break;
                            }
                        }
                        be5Var = be5Var2;
                    }
                    if (be5Var == null) {
                        be5 be5Var5 = new be5(this.K, getContext(), str2, zd2Var3);
                        if (z) {
                            this.a.add(be5Var5);
                            addView(be5Var5);
                            z9 = z10;
                        } else {
                            be5Var5.y = elapsedRealtime;
                            be5Var5.setAlpha(0.0f);
                            this.c.add(be5Var5);
                            addView(be5Var5);
                        }
                    } else {
                        be5Var.b = zd2Var3;
                    }
                    sharedInstance = voIPService;
                }
            } else if (this.a.isEmpty()) {
                be5 be5Var6 = new be5(this.K, getContext(), "avatar", null);
                this.a.add(be5Var6);
                addView(be5Var6);
                voIPService2 = sharedInstance;
                z9 = z10;
                i = 0;
                while (true) {
                    j = 2000;
                    if (i < this.c.size()) {
                        break;
                    }
                    be5 be5Var7 = (be5) this.c.get(i);
                    be5Var7.c(false);
                    if (be5Var7.K > 0.0f || elapsedRealtime - be5Var7.y >= 2000) {
                        this.c.remove(i);
                        this.a.add(be5Var7);
                        this.I = null;
                        i--;
                        z9 = z10;
                    }
                    i++;
                }
                if (!isEmpty) {
                    ArrayList arrayList3 = this.a;
                    int size8 = arrayList3.size();
                    boolean z12 = false;
                    int i11 = 0;
                    while (i11 < size8) {
                        Object obj4 = arrayList3.get(i11);
                        i11++;
                        z12 |= !(((be5) obj4).c == null ? z10 : false);
                    }
                    for (int size9 = this.a.size() - 1; size9 >= 0 && z12; size9--) {
                        be5 be5Var8 = (be5) this.a.get(size9);
                        if (be5Var8.c == null) {
                            this.a.remove(size9);
                            this.b.add(be5Var8);
                            z9 = z10;
                        }
                    }
                }
                ArrayList arrayList4 = this.a;
                size = arrayList4.size();
                z2 = false;
                boolean z13 = false;
                i2 = 0;
                while (i2 < size) {
                    Object obj5 = arrayList4.get(i2);
                    i2++;
                    be5 be5Var9 = (be5) obj5;
                    long j6 = j;
                    be5Var9.c(z10);
                    boolean z14 = be5Var9.L > 0.0f;
                    ArrayList arrayList5 = arrayList4;
                    float f2 = be5Var9.K;
                    if (f2 > 0.0f) {
                        f = f2;
                        z5 = true;
                    } else {
                        f = f2;
                        z5 = false;
                    }
                    if (z14 != z5 || (z5 && Math.abs(Math.log(f / r10)) > 0.10000000149011612d)) {
                        z2 = true;
                    }
                    if (!z5 && be5Var9.c != null && elapsedRealtime - be5Var9.E < j6) {
                        z13 = true;
                    }
                    j = j6;
                    arrayList4 = arrayList5;
                    z10 = true;
                }
                if (z2 && !z13) {
                    z9 = true;
                }
                if (!z9 || z) {
                    i3 = 1;
                    f(!z);
                } else {
                    i3 = 1;
                }
                j2 = 0;
                j3 = 0;
                long j7 = 0;
                i4 = 0;
                while (true) {
                    fl6Var = yd2Var.P;
                    if (i4 < fl6Var.m()) {
                        break;
                    }
                    TLRPC.GroupCallParticipant groupCallParticipant4 = (TLRPC.GroupCallParticipant) fl6Var.n(i4);
                    long j8 = fl6Var.j(i4);
                    if (groupCallParticipant4 == null || j8 == selfId) {
                        j5 = j2;
                    } else {
                        j5 = j2;
                        if (j3 == j2 || groupCallParticipant4.lastSpeakTime > j7) {
                            j7 = groupCallParticipant4.lastSpeakTime;
                            j3 = j8;
                        }
                    }
                    i4++;
                    j2 = j5;
                }
                j4 = j2;
                if (j3 == j4) {
                    this.G = j3;
                } else if (!isEmpty && !this.a.isEmpty()) {
                    i5 = 0;
                    if (((be5) this.a.get(0)).b != null) {
                        this.G = z77.B1(((be5) this.a.get(0)).b.a.peer);
                    }
                    if (j3 == j4) {
                        long j9 = this.G;
                        if (j9 != j4 && yd2Var.d.f(j9) != null) {
                            j3 = this.G;
                        } else if (voIPService2.getChat() != null) {
                            j3 = -voIPService2.getChat().id;
                        } else {
                            int i12 = i5;
                            while (true) {
                                if (i12 >= yd2Var.e.size()) {
                                    break;
                                }
                                long B12 = z77.B1(((TLRPC.GroupCallParticipant) yd2Var.e.get(i12)).peer);
                                if (B12 != selfId) {
                                    selfId = B12;
                                    break;
                                }
                                i12++;
                            }
                            j3 = selfId;
                        }
                    }
                    ArrayList arrayList6 = this.a;
                    size2 = arrayList6.size();
                    i6 = i5;
                    while (i6 < size2) {
                        Object obj6 = arrayList6.get(i6);
                        i6++;
                        be5 be5Var10 = (be5) obj6;
                        if (be5Var10.n == null) {
                            be5Var10.b();
                        }
                        prc prcVar2 = be5Var10.c;
                        int i13 = (prcVar2 == null || be5Var10.n == null || !prcVar2.d.c.P || elapsedRealtime - be5Var10.s >= 1500) ? i5 : i3;
                        prc prcVar3 = be5Var10.c;
                        if (prcVar3 != null && be5Var10.n != null && !prcVar3.d.c.P && (zd2Var = be5Var10.b) != null) {
                            boolean z15 = zd2Var.b;
                            TLRPC.GroupCallParticipant groupCallParticipant5 = zd2Var.a;
                            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = z15 ? groupCallParticipant5.presentation : groupCallParticipant5.video;
                            if (tL_groupCallParticipantVideo != null && !tL_groupCallParticipantVideo.paused && elapsedRealtime - be5Var10.E < 1200) {
                                i7 = i3;
                                z3 = (i13 == 0 || i7 != 0) ? i3 : i5;
                                if (be5Var10.F != z3) {
                                    be5Var10.F = z3;
                                    be5Var10.d.setVisibility(z3 != 0 ? 8 : i5);
                                    if (r11.a && be5Var10.c != null) {
                                        long elapsedRealtime2 = be5Var10.s == j4 ? -1L : SystemClock.elapsedRealtime() - be5Var10.s;
                                        StringBuilder sb = new StringBuilder("group call pip: ");
                                        sb.append(be5Var10.a);
                                        sb.append(z3 != 0 ? " video" : " avatar");
                                        sb.append(", last frame ");
                                        sb.append(elapsedRealtime2);
                                        sb.append(" ms ago, subscribed ");
                                        sb.append(be5Var10.n != null ? i3 : i5);
                                        sb.append(", rendered ");
                                        sb.append(be5Var10.c.d.c.P);
                                        zd4.b(sb.toString());
                                    }
                                    be5Var10.invalidate();
                                }
                                zd2 zd2Var4 = be5Var10.b;
                                B1 = zd2Var4 == null ? z77.B1(zd2Var4.a.peer) : j3;
                                if (B1 != be5Var10.G) {
                                    be5Var10.G = B1;
                                    fg7 s1 = fg7.s1(voIPService2.getAccount());
                                    if (bh3.D(B1)) {
                                        TLRPC.User X1 = s1.X1(Long.valueOf(B1));
                                        str = rgc.r(X1);
                                        chat = X1;
                                    } else {
                                        TLRPC.Chat M0 = s1.M0(Long.valueOf(-B1));
                                        if (M0 != null) {
                                            str = M0.title;
                                            chat = M0;
                                        } else {
                                            str = "";
                                            chat = M0;
                                        }
                                    }
                                    be5Var10.d.a(chat);
                                    be5Var10.e.setText(str);
                                }
                                TLRPC.GroupCallParticipant groupCallParticipant6 = (TLRPC.GroupCallParticipant) yd2Var.d.f(B1);
                                z4 = (groupCallParticipant6 != null || yd2Var.P.g(B1, null) == null) ? i5 : i3;
                                z91 z91Var = be5Var10.d;
                                float f3 = z4 == 0 ? groupCallParticipant6.amplitude : 0.0f;
                                z91Var.w = z4;
                                z91Var.r = Math.min(1.0f, Math.max(0.0f, (f3 * 15.0f) / 80.0f));
                                z91Var.invalidate();
                                if (be5Var10.H == z4) {
                                    be5Var10.H = z4;
                                    be5Var10.invalidate();
                                }
                            }
                        }
                        i7 = i5;
                        if (i13 == 0) {
                        }
                        if (be5Var10.F != z3) {
                        }
                        zd2 zd2Var42 = be5Var10.b;
                        if (zd2Var42 == null) {
                        }
                        if (B1 != be5Var10.G) {
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant62 = (TLRPC.GroupCallParticipant) yd2Var.d.f(B1);
                        if (groupCallParticipant62 != null) {
                        }
                        z91 z91Var2 = be5Var10.d;
                        if (z4 == 0) {
                        }
                        z91Var2.w = z4;
                        z91Var2.r = Math.min(1.0f, Math.max(0.0f, (f3 * 15.0f) / 80.0f));
                        z91Var2.invalidate();
                        if (be5Var10.H == z4) {
                        }
                    }
                }
                i5 = 0;
                if (j3 == j4) {
                }
                ArrayList arrayList62 = this.a;
                size2 = arrayList62.size();
                i6 = i5;
                while (i6 < size2) {
                }
            }
            voIPService2 = sharedInstance;
            i = 0;
            while (true) {
                j = 2000;
                if (i < this.c.size()) {
                }
                i++;
            }
            if (!isEmpty) {
            }
            ArrayList arrayList42 = this.a;
            size = arrayList42.size();
            z2 = false;
            boolean z132 = false;
            i2 = 0;
            while (i2 < size) {
            }
            if (z2) {
                z9 = true;
            }
            if (z9) {
            }
            i3 = 1;
            f(!z);
            j2 = 0;
            j3 = 0;
            long j72 = 0;
            i4 = 0;
            while (true) {
                fl6Var = yd2Var.P;
                if (i4 < fl6Var.m()) {
                }
                i4++;
                j2 = j5;
            }
            j4 = j2;
            if (j3 == j4) {
            }
            i5 = 0;
            if (j3 == j4) {
            }
            ArrayList arrayList622 = this.a;
            size2 = arrayList622.size();
            i6 = i5;
            while (i6 < size2) {
            }
        }
    }

    public final void j() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            be5 be5Var = (be5) obj;
            float[] fArr = be5Var.O;
            int round = Math.round((fArr[2] - fArr[0]) * width);
            float[] fArr2 = be5Var.O;
            int round2 = Math.round((fArr2[3] - fArr2[1]) * height);
            int max = Math.max(1, round);
            int max2 = Math.max(1, round2);
            float f = be5Var.K;
            if (f > 0.0f) {
                float f2 = max;
                float f3 = max2;
                if (f2 / f3 > f) {
                    max2 = Math.round(f2 / f);
                } else {
                    max = Math.round(f3 * f);
                }
            }
            if (max != be5Var.S || max2 != be5Var.T) {
                be5Var.S = max;
                be5Var.T = max2;
                be5Var.requestLayout();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M = gl.M(6.0f);
        int M2 = gl.M(6.0f);
        int M3 = gl.M(6.0f);
        ImageView imageView = this.e;
        imageView.layout(M, M2, imageView.getMeasuredWidth() + M3, imageView.getMeasuredHeight() + gl.M(6.0f));
        int i5 = i3 - i;
        TextView textView = this.d;
        int measuredWidth = (i5 - textView.getMeasuredWidth()) / 2;
        textView.layout(measuredWidth, gl.M(8.0f), textView.getMeasuredWidth() + measuredWidth, textView.getMeasuredHeight() + gl.M(8.0f));
        this.f.layout(0, 0, i5, i4 - i2);
        d();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.e.measure(View.MeasureSpec.makeMeasureSpec(gl.M(28.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(28.0f), TLObject.FLAG_30));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(64.0f)), TLObject.FLAG_30), 0);
        this.f.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j();
        if (this.y && i > 0 && i2 > 0 && e(i, i2)) {
            post(this.E);
        } else {
            if (this.y) {
                return;
            }
            post(new yd5(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.I = null;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.I = null;
    }
}
