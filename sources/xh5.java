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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xh5 extends ViewGroup {
    public final wh5 H;
    public float I;
    public long J;
    public long K;
    public int[] L;
    public final qu3 M;
    public final /* synthetic */ ix0 N;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final TextView d;
    public final ImageView e;
    public final eb1 f;
    public final int h;
    public float n;
    public float r;
    public ValueAnimator s;
    public boolean w;
    public long x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh5(ix0 ix0Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.N = ix0Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.h = nm.M(2.0f);
        this.r = 1.0f;
        this.H = new wh5(this, (byte) 1);
        this.M = new qu3(this, (byte) 17);
        setBackgroundColor(-16777216);
        setChildrenDrawingOrderEnabled(true);
        this.n = ix0Var.a;
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(aje.I(nm.M(28.0f), 1711276032));
        addView(imageView);
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1275068417);
        textView.setTextSize(1, 11.0f);
        textView.setSingleLine();
        textView.setGravity(1);
        textView.setShadowLayer(nm.M(2.0f), 0.0f, 0.0f, TLObject.FLAG_31);
        textView.setVisibility(8);
        addView(textView);
        eb1 eb1Var = new eb1(launchActivity);
        this.f = eb1Var;
        addView(eb1Var);
    }

    public final void a() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zh5 zh5Var = (zh5) obj;
            zh5Var.a();
            removeView(zh5Var);
        }
        arrayList.clear();
        this.L = null;
    }

    public final boolean b() {
        Activity X = nm.X(getContext());
        return X != null && nm.J1(X) && SystemClock.elapsedRealtime() - this.x > 1000;
    }

    public final void c(zh5 zh5Var, int i, int i2) {
        float[] fArr = zh5Var.S;
        float f = this.r;
        for (int i3 = 0; i3 < 4; i3++) {
            float f2 = zh5Var.Q[i3];
            fArr[i3] = rh4.z(zh5Var.R[i3], f2, f, f2);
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
        if (zh5Var.getMeasuredWidth() != max || zh5Var.getMeasuredHeight() != max2 || zh5Var.isLayoutRequested()) {
            zh5Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(max2, TLObject.FLAG_30));
        }
        zh5Var.layout(round, round2, max + round, max2 + round2);
        float f11 = this.r;
        float f12 = zh5Var.T;
        float f13 = ((zh5Var.U - f12) * f11) + f12;
        zh5Var.setAlpha(f13);
        float f14 = (f13 * 0.2f) + 0.8f;
        zh5Var.setScaleX(f14);
        zh5Var.setScaleY(f14);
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
            c((zh5) obj, width, height);
        }
        ArrayList arrayList2 = this.a;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            c((zh5) obj2, width, height);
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
            zh5 zh5Var = (zh5) arrayList.get(i2);
            float f = zh5Var.N;
            fArr[i2] = f;
            oe2 oe2Var = zh5Var.b;
            fArr2[i2] = (oe2Var == null || !oe2Var.b) ? 1.0f : 2.0f;
            boolean z4 = zh5Var.P;
            iArr[i2] = z4 ? i2 : -1;
            z3 |= z4 && zh5Var.O <= 0.0f && f > 0.0f;
        }
        tn7 a = nsh.a(fArr, fArr2, 0.45f, 2.35f, iArr, z3 ? 0.0f : this.n);
        int width = getWidth();
        int height = getHeight();
        float f2 = 0.001f;
        if (Math.abs(a.a - this.n) > 0.001f || width <= 0 || height <= 0 || e(width, height) || !b()) {
            z2 = false;
        } else {
            float f3 = width / height;
            a = nsh.a(fArr, fArr2, f3, f3, iArr, 0.0f);
            z2 = true;
        }
        this.I = a.a;
        if (y21.a) {
            StringBuilder sb = new StringBuilder("group call pip: mosaic ");
            sb.append(Arrays.toString(fArr));
            sb.append(z2 ? " in the window" : "");
            sb.append(" -> ");
            sb.append(a);
            tg4.b(sb.toString());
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
            zh5 zh5Var2 = (zh5) obj;
            float f4 = this.r;
            float f5 = f2;
            float[] fArr3 = zh5Var2.Q;
            for (int i4 = 0; i4 < 4; i4++) {
                float f6 = fArr3[i4];
                fArr3[i4] = rh4.z(zh5Var2.R[i4], f6, f4, f6);
            }
            float f7 = zh5Var2.T;
            zh5Var2.T = rh4.z(zh5Var2.U, f7, f4, f7);
            f2 = f5;
        }
        float f8 = f2;
        ArrayList arrayList2 = this.b;
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            zh5 zh5Var3 = (zh5) obj2;
            float f9 = this.r;
            float[] fArr4 = zh5Var3.Q;
            float[] fArr5 = zh5Var3.R;
            int i6 = 0;
            while (i6 < i) {
                float f10 = fArr4[i6];
                fArr4[i6] = rh4.z(fArr5[i6], f10, f9, f10);
                i6++;
                i = 4;
            }
            float f11 = zh5Var3.T;
            zh5Var3.T = rh4.z(zh5Var3.U, f11, f9, f11);
            System.arraycopy(zh5Var3.Q, 0, fArr5, 0, 4);
            zh5Var3.U = 0.0f;
            i = 4;
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            zh5 zh5Var4 = (zh5) arrayList.get(i7);
            System.arraycopy(a.b, i7 << 2, zh5Var4.R, 0, 4);
            zh5Var4.U = 1.0f;
            zh5Var4.O = fArr[i7];
            if (!zh5Var4.P || !z) {
                System.arraycopy(zh5Var4.R, 0, zh5Var4.Q, 0, 4);
                zh5Var4.T = z ? 0.0f : 1.0f;
                zh5Var4.P = true;
            }
        }
        for (int i8 : a.c) {
            arrayList3.add((zh5) arrayList.get(i8));
        }
        arrayList.clear();
        arrayList.addAll(arrayList3);
        this.L = null;
        boolean z5 = !z2 && Math.abs(a.a - this.n) > f8;
        if (z5) {
            this.n = a.a;
            xm8 xm8Var = (xm8) this.N.b;
            if (xm8Var != null) {
                xm8Var.e();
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
        wh5 wh5Var = this.H;
        nm.r(wh5Var);
        if (z) {
            this.r = 0.0f;
            if (!z5 || getWidth() <= 0 || getHeight() <= 0 || e(getWidth(), getHeight())) {
                g();
            } else {
                this.y = true;
                nm.i3(wh5Var, 500L);
            }
        } else {
            this.r = 1.0f;
            a();
        }
        d();
    }

    public final void g() {
        this.y = false;
        nm.r(this.H);
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.s.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s = ofFloat;
        ofFloat.setDuration(420L);
        this.s.setInterpolator(h63.h);
        this.s.addUpdateListener(new nd4(this, (byte) 21));
        this.s.addListener(new ti4(this, (byte) 12));
        this.s.start();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int[] iArr = this.L;
        if (iArr == null || iArr.length != i) {
            iArr = new int[i];
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                int indexOfChild = indexOfChild((zh5) obj);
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
                int indexOfChild2 = indexOfChild((zh5) obj2);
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
                int indexOfChild3 = indexOfChild((zh5) obj3);
                if (indexOfChild3 >= 0 && i3 < i) {
                    iArr[i3] = indexOfChild3;
                    i3++;
                }
            }
            for (int i7 = 0; i7 < i && i3 < i; i7++) {
                if (!(getChildAt(i7) instanceof zh5)) {
                    iArr[i3] = i7;
                    i3++;
                }
            }
            if (i3 != i) {
                for (int i8 = 0; i8 < i; i8++) {
                    iArr[i8] = i8;
                }
            }
            this.L = iArr;
        }
        return iArr[i2];
    }

    public final void h() {
        if (this.w) {
            int i = 0;
            this.w = false;
            nm.r(this.M);
            this.f.b();
            this.y = false;
            nm.r(this.H);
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
                zh5 zh5Var = (zh5) obj;
                zh5Var.a();
                removeView(zh5Var);
            }
            ArrayList arrayList2 = this.b;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                zh5 zh5Var2 = (zh5) obj2;
                zh5Var2.a();
                removeView(zh5Var2);
            }
            ArrayList arrayList3 = this.c;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                zh5 zh5Var3 = (zh5) obj3;
                zh5Var3.a();
                removeView(zh5Var3);
            }
            arrayList.clear();
            arrayList2.clear();
            arrayList3.clear();
            this.r = 1.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x030c A[EDGE_INSN: B:146:0x030c->B:147:0x030c BREAK  A[LOOP:7: B:130:0x02dc->B:141:0x0307], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x038a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0219 A[EDGE_INSN: B:72:0x0219->B:73:0x0219 BREAK  A[LOOP:3: B:62:0x01de->B:69:0x0216], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z) {
        VoIPService voIPService;
        zh5 zh5Var;
        zh5 zh5Var2;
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
        xo6 xo6Var;
        long j4;
        int i5;
        int size2;
        int i6;
        int i7;
        boolean z3;
        long G1;
        boolean z4;
        String str;
        tub tubVar;
        oe2 oe2Var;
        long j5;
        float f;
        boolean z5;
        boolean z6;
        if (this.w) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ne2 ne2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
            if (sharedInstance == null || ne2Var == null) {
                return;
            }
            long selfId = sharedInstance.getSelfId();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            TextView textView = this.d;
            this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
            this.f.c();
            long c = ttg.c();
            if (c != this.K) {
                this.K = c;
                xm8 xm8Var = (xm8) this.N.b;
                if (xm8Var != null) {
                    xm8Var.e();
                }
            }
            int callState = sharedInstance.getCallState();
            if (callState == 5) {
                textView.setText(ki6.M0(2131742698, null));
                textView.setVisibility(0);
            } else if (callState != 3) {
                textView.setText(ki6.M0(2131742864, null));
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList a = ix0.a(selfId, ne2Var);
            int size3 = a.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj = a.get(i8);
                i8++;
                oe2 oe2Var2 = (oe2) obj;
                boolean z7 = oe2Var2.b;
                d1c d1cVar = oe2Var2.a;
                linkedHashMap.put(z7 ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint, oe2Var2);
            }
            boolean isEmpty = linkedHashMap.isEmpty();
            boolean z8 = true;
            int size4 = this.a.size() - 1;
            boolean z9 = false;
            while (size4 >= 0) {
                zh5 zh5Var3 = (zh5) this.a.get(size4);
                jjf jjfVar = zh5Var3.c;
                if (!isEmpty ? jjfVar == null || linkedHashMap.containsKey(zh5Var3.a) : jjfVar == null) {
                    z6 = z8;
                } else {
                    this.a.remove(size4);
                    zh5Var3.getClass();
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    d1c d1cVar2 = zh5Var3.n;
                    if (d1cVar2 == null || sharedInstance3 == null) {
                        z6 = z8;
                    } else {
                        z6 = z8;
                        sharedInstance3.removeExtraRemoteSink(d1cVar2, zh5Var3.r, zh5Var3.a0);
                    }
                    zh5Var3.n = null;
                    this.b.add(zh5Var3);
                    z9 = z6;
                }
                size4--;
                z8 = z6;
            }
            boolean z10 = z8;
            for (int size5 = this.c.size() - 1; size5 >= 0; size5--) {
                zh5 zh5Var4 = (zh5) this.c.get(size5);
                if (!linkedHashMap.containsKey(zh5Var4.a)) {
                    this.c.remove(size5);
                    zh5Var4.a();
                    removeView(zh5Var4);
                    this.L = null;
                }
            }
            if (!isEmpty) {
                for (oe2 oe2Var3 : linkedHashMap.values()) {
                    boolean z11 = oe2Var3.b;
                    d1c d1cVar3 = oe2Var3.a;
                    String str2 = z11 ? d1cVar3.presentationEndpoint : d1cVar3.videoEndpoint;
                    ArrayList arrayList = this.a;
                    int size6 = arrayList.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size6) {
                            voIPService = sharedInstance;
                            zh5Var = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        zh5Var = (zh5) obj2;
                        voIPService = sharedInstance;
                        if (TextUtils.equals(zh5Var.a, str2)) {
                            break;
                        } else {
                            sharedInstance = voIPService;
                        }
                    }
                    if (zh5Var == null) {
                        ArrayList arrayList2 = this.c;
                        int size7 = arrayList2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size7) {
                                zh5Var2 = null;
                                break;
                            }
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            zh5Var2 = (zh5) obj3;
                            if (TextUtils.equals(zh5Var2.a, str2)) {
                                break;
                            }
                        }
                        zh5Var = zh5Var2;
                    }
                    if (zh5Var == null) {
                        zh5 zh5Var5 = new zh5(this.N, getContext(), str2, oe2Var3);
                        if (z) {
                            this.a.add(zh5Var5);
                            addView(zh5Var5);
                            z9 = z10;
                        } else {
                            zh5Var5.y = elapsedRealtime;
                            zh5Var5.setAlpha(0.0f);
                            this.c.add(zh5Var5);
                            addView(zh5Var5);
                        }
                    } else {
                        zh5Var.b = oe2Var3;
                    }
                    sharedInstance = voIPService;
                }
            } else if (this.a.isEmpty()) {
                zh5 zh5Var6 = new zh5(this.N, getContext(), "avatar", null);
                this.a.add(zh5Var6);
                addView(zh5Var6);
                voIPService2 = sharedInstance;
                z9 = z10;
                i = 0;
                while (true) {
                    j = 2000;
                    if (i < this.c.size()) {
                        break;
                    }
                    zh5 zh5Var7 = (zh5) this.c.get(i);
                    zh5Var7.c(false);
                    if (zh5Var7.N > 0.0f || elapsedRealtime - zh5Var7.y >= 2000) {
                        this.c.remove(i);
                        this.a.add(zh5Var7);
                        this.L = null;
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
                        z12 |= !(((zh5) obj4).c == null ? z10 : false);
                    }
                    for (int size9 = this.a.size() - 1; size9 >= 0 && z12; size9--) {
                        zh5 zh5Var8 = (zh5) this.a.get(size9);
                        if (zh5Var8.c == null) {
                            this.a.remove(size9);
                            this.b.add(zh5Var8);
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
                    zh5 zh5Var9 = (zh5) obj5;
                    long j6 = j;
                    zh5Var9.c(z10);
                    boolean z14 = zh5Var9.O > 0.0f;
                    ArrayList arrayList5 = arrayList4;
                    float f2 = zh5Var9.N;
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
                    if (!z5 && zh5Var9.c != null && elapsedRealtime - zh5Var9.H < j6) {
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
                    xo6Var = ne2Var.P;
                    if (i4 < xo6Var.m()) {
                        break;
                    }
                    d1c d1cVar4 = (d1c) xo6Var.n(i4);
                    long j8 = xo6Var.j(i4);
                    if (d1cVar4 == null || j8 == selfId) {
                        j5 = j2;
                    } else {
                        j5 = j2;
                        if (j3 == j2 || d1cVar4.lastSpeakTime > j7) {
                            j7 = d1cVar4.lastSpeakTime;
                            j3 = j8;
                        }
                    }
                    i4++;
                    j2 = j5;
                }
                j4 = j2;
                if (j3 == j4) {
                    this.J = j3;
                } else if (!isEmpty && !this.a.isEmpty()) {
                    i5 = 0;
                    if (((zh5) this.a.get(0)).b != null) {
                        this.J = xa7.G1(((zh5) this.a.get(0)).b.a.peer);
                    }
                    if (j3 == j4) {
                        long j9 = this.J;
                        if (j9 != j4 && ne2Var.d.f(j9) != null) {
                            j3 = this.J;
                        } else if (voIPService2.getChat() != null) {
                            j3 = -voIPService2.getChat().id;
                        } else {
                            int i12 = i5;
                            while (true) {
                                if (i12 >= ne2Var.e.size()) {
                                    break;
                                }
                                long G12 = xa7.G1(((d1c) ne2Var.e.get(i12)).peer);
                                if (G12 != selfId) {
                                    selfId = G12;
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
                        zh5 zh5Var10 = (zh5) obj6;
                        if (zh5Var10.n == null) {
                            zh5Var10.b();
                        }
                        jjf jjfVar2 = zh5Var10.c;
                        int i13 = (jjfVar2 == null || zh5Var10.n == null || !jjfVar2.d.c.S || elapsedRealtime - zh5Var10.s >= 1500) ? i5 : i3;
                        jjf jjfVar3 = zh5Var10.c;
                        if (jjfVar3 != null && zh5Var10.n != null && !jjfVar3.d.c.S && (oe2Var = zh5Var10.b) != null) {
                            boolean z15 = oe2Var.b;
                            d1c d1cVar5 = oe2Var.a;
                            e1c e1cVar = z15 ? d1cVar5.presentation : d1cVar5.video;
                            if (e1cVar != null && !e1cVar.paused && elapsedRealtime - zh5Var10.H < 1200) {
                                i7 = i3;
                                z3 = (i13 == 0 || i7 != 0) ? i3 : i5;
                                if (zh5Var10.I != z3) {
                                    zh5Var10.I = z3;
                                    zh5Var10.d.setVisibility(z3 != 0 ? 8 : i5);
                                    if (y21.a && zh5Var10.c != null) {
                                        long elapsedRealtime2 = zh5Var10.s == j4 ? -1L : SystemClock.elapsedRealtime() - zh5Var10.s;
                                        StringBuilder sb = new StringBuilder("group call pip: ");
                                        sb.append(zh5Var10.a);
                                        sb.append(z3 != 0 ? " video" : " avatar");
                                        sb.append(", last frame ");
                                        sb.append(elapsedRealtime2);
                                        sb.append(" ms ago, subscribed ");
                                        sb.append(zh5Var10.n != null ? i3 : i5);
                                        sb.append(", rendered ");
                                        sb.append(zh5Var10.c.d.c.S);
                                        tg4.b(sb.toString());
                                    }
                                    zh5Var10.invalidate();
                                }
                                oe2 oe2Var4 = zh5Var10.b;
                                G1 = oe2Var4 == null ? xa7.G1(oe2Var4.a.peer) : j3;
                                if (G1 != zh5Var10.J) {
                                    zh5Var10.J = G1;
                                    gj7 w1 = gj7.w1(voIPService2.getAccount());
                                    if (fj3.D(G1)) {
                                        qzc b2 = w1.b2(Long.valueOf(G1));
                                        str = n6f.r(b2);
                                        tubVar = b2;
                                    } else {
                                        tub O0 = w1.O0(Long.valueOf(-G1));
                                        if (O0 != null) {
                                            str = O0.title;
                                            tubVar = O0;
                                        } else {
                                            str = "";
                                            tubVar = O0;
                                        }
                                    }
                                    zh5Var10.d.a(tubVar);
                                    zh5Var10.e.setText(str);
                                }
                                d1c d1cVar6 = (d1c) ne2Var.d.f(G1);
                                z4 = (d1cVar6 != null || ne2Var.P.g(G1, null) == null) ? i5 : i3;
                                bb1 bb1Var = zh5Var10.d;
                                float f3 = z4 == 0 ? d1cVar6.amplitude : 0.0f;
                                bb1Var.w = z4;
                                bb1Var.r = Math.min(1.0f, Math.max(0.0f, (f3 * 15.0f) / 80.0f));
                                bb1Var.invalidate();
                                if (zh5Var10.K == z4) {
                                    zh5Var10.K = z4;
                                    zh5Var10.invalidate();
                                }
                            }
                        }
                        i7 = i5;
                        if (i13 == 0) {
                        }
                        if (zh5Var10.I != z3) {
                        }
                        oe2 oe2Var42 = zh5Var10.b;
                        if (oe2Var42 == null) {
                        }
                        if (G1 != zh5Var10.J) {
                        }
                        d1c d1cVar62 = (d1c) ne2Var.d.f(G1);
                        if (d1cVar62 != null) {
                        }
                        bb1 bb1Var2 = zh5Var10.d;
                        if (z4 == 0) {
                        }
                        bb1Var2.w = z4;
                        bb1Var2.r = Math.min(1.0f, Math.max(0.0f, (f3 * 15.0f) / 80.0f));
                        bb1Var2.invalidate();
                        if (zh5Var10.K == z4) {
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
                xo6Var = ne2Var.P;
                if (i4 < xo6Var.m()) {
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
            zh5 zh5Var = (zh5) obj;
            float[] fArr = zh5Var.R;
            int round = Math.round((fArr[2] - fArr[0]) * width);
            float[] fArr2 = zh5Var.R;
            int round2 = Math.round((fArr2[3] - fArr2[1]) * height);
            int max = Math.max(1, round);
            int max2 = Math.max(1, round2);
            float f = zh5Var.N;
            if (f > 0.0f) {
                float f2 = max;
                float f3 = max2;
                if (f2 / f3 > f) {
                    max2 = Math.round(f2 / f);
                } else {
                    max = Math.round(f3 * f);
                }
            }
            if (max != zh5Var.V || max2 != zh5Var.W) {
                zh5Var.V = max;
                zh5Var.W = max2;
                zh5Var.requestLayout();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        int M3 = nm.M(6.0f);
        ImageView imageView = this.e;
        imageView.layout(M, M2, imageView.getMeasuredWidth() + M3, imageView.getMeasuredHeight() + nm.M(6.0f));
        int i5 = i3 - i;
        TextView textView = this.d;
        int measuredWidth = (i5 - textView.getMeasuredWidth()) / 2;
        textView.layout(measuredWidth, nm.M(8.0f), textView.getMeasuredWidth() + measuredWidth, textView.getMeasuredHeight() + nm.M(8.0f));
        this.f.layout(0, 0, i5, i4 - i2);
        d();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.e.measure(View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(64.0f)), TLObject.FLAG_30), 0);
        this.f.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j();
        if (this.y && i > 0 && i2 > 0 && e(i, i2)) {
            post(this.H);
        } else {
            if (this.y) {
                return;
            }
            post(new wh5(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.L = null;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.L = null;
    }
}
