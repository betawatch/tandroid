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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xb5 extends ViewGroup {
    public final wb5 E;
    public float F;
    public long G;
    public long H;
    public int[] I;
    public final i04 J;
    public final /* synthetic */ ac5 K;
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final TextView d;
    public final ImageView e;
    public final q91 f;
    public final int h;
    public float n;
    public float r;
    public ValueAnimator s;
    public boolean w;
    public long x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb5(ac5 ac5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.K = ac5Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.h = gl.M(2.0f);
        this.r = 1.0f;
        this.E = new wb5(this, (byte) 1);
        this.J = new i04(this, (byte) 12);
        setBackgroundColor(-16777216);
        setChildrenDrawingOrderEnabled(true);
        this.n = ac5Var.c;
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(pqb.K(gl.M(28.0f), 1711276032));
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
        q91 q91Var = new q91(launchActivity);
        this.f = q91Var;
        addView(q91Var);
    }

    public final void a() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zb5 zb5Var = (zb5) obj;
            zb5Var.a();
            removeView(zb5Var);
        }
        arrayList.clear();
        this.I = null;
    }

    public final boolean b() {
        Activity X = gl.X(getContext());
        return X != null && gl.G1(X) && SystemClock.elapsedRealtime() - this.x > 1000;
    }

    public final void c(zb5 zb5Var, int i, int i2) {
        float[] fArr = zb5Var.P;
        float f = this.r;
        for (int i3 = 0; i3 < 4; i3++) {
            float f2 = zb5Var.N[i3];
            fArr[i3] = me4.A(zb5Var.O[i3], f2, f, f2);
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
        if (zb5Var.getMeasuredWidth() != max || zb5Var.getMeasuredHeight() != max2 || zb5Var.isLayoutRequested()) {
            zb5Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(max2, TLObject.FLAG_30));
        }
        zb5Var.layout(round, round2, max + round, max2 + round2);
        float f11 = this.r;
        float f12 = zb5Var.Q;
        float f13 = ((zb5Var.R - f12) * f11) + f12;
        zb5Var.setAlpha(f13);
        float f14 = (f13 * 0.2f) + 0.8f;
        zb5Var.setScaleX(f14);
        zb5Var.setScaleY(f14);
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
            c((zb5) obj, width, height);
        }
        ArrayList arrayList2 = this.a;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            c((zb5) obj2, width, height);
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
            zb5 zb5Var = (zb5) arrayList.get(i2);
            float f = zb5Var.K;
            fArr[i2] = f;
            ed2 ed2Var = zb5Var.b;
            fArr2[i2] = (ed2Var == null || !ed2Var.b) ? 1.0f : 2.0f;
            boolean z4 = zb5Var.M;
            iArr[i2] = z4 ? i2 : -1;
            z3 |= z4 && zb5Var.L <= 0.0f && f > 0.0f;
        }
        ni7 a = uwe.a(fArr, fArr2, 0.45f, 2.35f, iArr, z3 ? 0.0f : this.n);
        int width = getWidth();
        int height = getHeight();
        float f2 = 0.001f;
        if (Math.abs(a.a - this.n) > 0.001f || width <= 0 || height <= 0 || e(width, height) || !b()) {
            z2 = false;
        } else {
            float f3 = width / height;
            a = uwe.a(fArr, fArr2, f3, f3, iArr, 0.0f);
            z2 = true;
        }
        this.F = a.a;
        if (g11.a) {
            StringBuilder sb = new StringBuilder("group call pip: mosaic ");
            sb.append(Arrays.toString(fArr));
            sb.append(z2 ? " in the window" : "");
            sb.append(" -> ");
            sb.append(a);
            yc4.b(sb.toString());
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
            zb5 zb5Var2 = (zb5) obj;
            float f4 = this.r;
            float f5 = f2;
            float[] fArr3 = zb5Var2.N;
            for (int i4 = 0; i4 < 4; i4++) {
                float f6 = fArr3[i4];
                fArr3[i4] = me4.A(zb5Var2.O[i4], f6, f4, f6);
            }
            float f7 = zb5Var2.Q;
            zb5Var2.Q = me4.A(zb5Var2.R, f7, f4, f7);
            f2 = f5;
        }
        float f8 = f2;
        ArrayList arrayList2 = this.b;
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            zb5 zb5Var3 = (zb5) obj2;
            float f9 = this.r;
            float[] fArr4 = zb5Var3.N;
            float[] fArr5 = zb5Var3.O;
            int i6 = 0;
            while (i6 < i) {
                float f10 = fArr4[i6];
                fArr4[i6] = me4.A(fArr5[i6], f10, f9, f10);
                i6++;
                i = 4;
            }
            float f11 = zb5Var3.Q;
            zb5Var3.Q = me4.A(zb5Var3.R, f11, f9, f11);
            System.arraycopy(zb5Var3.N, 0, fArr5, 0, 4);
            zb5Var3.R = 0.0f;
            i = 4;
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            zb5 zb5Var4 = (zb5) arrayList.get(i7);
            System.arraycopy(a.b, i7 << 2, zb5Var4.O, 0, 4);
            zb5Var4.R = 1.0f;
            zb5Var4.L = fArr[i7];
            if (!zb5Var4.M || !z) {
                System.arraycopy(zb5Var4.O, 0, zb5Var4.N, 0, 4);
                zb5Var4.Q = z ? 0.0f : 1.0f;
                zb5Var4.M = true;
            }
        }
        for (int i8 : a.c) {
            arrayList3.add((zb5) arrayList.get(i8));
        }
        arrayList.clear();
        arrayList.addAll(arrayList3);
        this.I = null;
        boolean z5 = !z2 && Math.abs(a.a - this.n) > f8;
        if (z5) {
            this.n = a.a;
            og8 og8Var = this.K.a;
            if (og8Var != null) {
                og8Var.e();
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
        wb5 wb5Var = this.E;
        gl.r(wb5Var);
        if (z) {
            this.r = 0.0f;
            if (!z5 || getWidth() <= 0 || getHeight() <= 0 || e(getWidth(), getHeight())) {
                g();
            } else {
                this.y = true;
                gl.e3(wb5Var, 500L);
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
        this.s.setInterpolator(t43.h);
        this.s.addUpdateListener(new zh4(this, (byte) 9));
        this.s.addListener(new ln2(this, (byte) 29));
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
                int indexOfChild = indexOfChild((zb5) obj);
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
                int indexOfChild2 = indexOfChild((zb5) obj2);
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
                int indexOfChild3 = indexOfChild((zb5) obj3);
                if (indexOfChild3 >= 0 && i3 < i) {
                    iArr[i3] = indexOfChild3;
                    i3++;
                }
            }
            for (int i7 = 0; i7 < i && i3 < i; i7++) {
                if (!(getChildAt(i7) instanceof zb5)) {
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
                zb5 zb5Var = (zb5) obj;
                zb5Var.a();
                removeView(zb5Var);
            }
            ArrayList arrayList2 = this.b;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                zb5 zb5Var2 = (zb5) obj2;
                zb5Var2.a();
                removeView(zb5Var2);
            }
            ArrayList arrayList3 = this.c;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                zb5 zb5Var3 = (zb5) obj3;
                zb5Var3.a();
                removeView(zb5Var3);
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
        zb5 zb5Var;
        zb5 zb5Var2;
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
        ej6 ej6Var;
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
        ed2 ed2Var;
        long j5;
        float f;
        boolean z5;
        boolean z6;
        if (this.w) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            dd2 dd2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
            if (sharedInstance == null || dd2Var == null) {
                return;
            }
            long selfId = sharedInstance.getSelfId();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            TextView textView = this.d;
            this.e.setImageResource(sharedInstance.isMicMute() ? R.drawable.msg_voice_muted : R.drawable.msg_voice_unmuted);
            this.f.c();
            long c = m91.c();
            if (c != this.H) {
                this.H = c;
                og8 og8Var = this.K.a;
                if (og8Var != null) {
                    og8Var.e();
                }
            }
            int callState = sharedInstance.getCallState();
            if (callState == 5) {
                textView.setText(sc6.M0(2131742897, null));
                textView.setVisibility(0);
            } else if (callState != 3) {
                textView.setText(sc6.M0(2131743063, null));
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList a = ac5.a(selfId, dd2Var);
            int size3 = a.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj = a.get(i8);
                i8++;
                ed2 ed2Var2 = (ed2) obj;
                boolean z7 = ed2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = ed2Var2.a;
                linkedHashMap.put(z7 ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, ed2Var2);
            }
            boolean isEmpty = linkedHashMap.isEmpty();
            boolean z8 = true;
            int size4 = this.a.size() - 1;
            boolean z9 = false;
            while (size4 >= 0) {
                zb5 zb5Var3 = (zb5) this.a.get(size4);
                apc apcVar = zb5Var3.c;
                if (!isEmpty ? apcVar == null || linkedHashMap.containsKey(zb5Var3.a) : apcVar == null) {
                    z6 = z8;
                } else {
                    this.a.remove(size4);
                    zb5Var3.getClass();
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    TLRPC.GroupCallParticipant groupCallParticipant2 = zb5Var3.n;
                    if (groupCallParticipant2 == null || sharedInstance3 == null) {
                        z6 = z8;
                    } else {
                        z6 = z8;
                        sharedInstance3.removeExtraRemoteSink(groupCallParticipant2, zb5Var3.r, zb5Var3.U);
                    }
                    zb5Var3.n = null;
                    this.b.add(zb5Var3);
                    z9 = z6;
                }
                size4--;
                z8 = z6;
            }
            boolean z10 = z8;
            for (int size5 = this.c.size() - 1; size5 >= 0; size5--) {
                zb5 zb5Var4 = (zb5) this.c.get(size5);
                if (!linkedHashMap.containsKey(zb5Var4.a)) {
                    this.c.remove(size5);
                    zb5Var4.a();
                    removeView(zb5Var4);
                    this.I = null;
                }
            }
            if (!isEmpty) {
                for (ed2 ed2Var3 : linkedHashMap.values()) {
                    boolean z11 = ed2Var3.b;
                    TLRPC.GroupCallParticipant groupCallParticipant3 = ed2Var3.a;
                    String str2 = z11 ? groupCallParticipant3.presentationEndpoint : groupCallParticipant3.videoEndpoint;
                    ArrayList arrayList = this.a;
                    int size6 = arrayList.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size6) {
                            voIPService = sharedInstance;
                            zb5Var = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        zb5Var = (zb5) obj2;
                        voIPService = sharedInstance;
                        if (TextUtils.equals(zb5Var.a, str2)) {
                            break;
                        } else {
                            sharedInstance = voIPService;
                        }
                    }
                    if (zb5Var == null) {
                        ArrayList arrayList2 = this.c;
                        int size7 = arrayList2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size7) {
                                zb5Var2 = null;
                                break;
                            }
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            zb5Var2 = (zb5) obj3;
                            if (TextUtils.equals(zb5Var2.a, str2)) {
                                break;
                            }
                        }
                        zb5Var = zb5Var2;
                    }
                    if (zb5Var == null) {
                        zb5 zb5Var5 = new zb5(this.K, getContext(), str2, ed2Var3);
                        if (z) {
                            this.a.add(zb5Var5);
                            addView(zb5Var5);
                            z9 = z10;
                        } else {
                            zb5Var5.y = elapsedRealtime;
                            zb5Var5.setAlpha(0.0f);
                            this.c.add(zb5Var5);
                            addView(zb5Var5);
                        }
                    } else {
                        zb5Var.b = ed2Var3;
                    }
                    sharedInstance = voIPService;
                }
            } else if (this.a.isEmpty()) {
                zb5 zb5Var6 = new zb5(this.K, getContext(), "avatar", null);
                this.a.add(zb5Var6);
                addView(zb5Var6);
                voIPService2 = sharedInstance;
                z9 = z10;
                i = 0;
                while (true) {
                    j = 2000;
                    if (i < this.c.size()) {
                        break;
                    }
                    zb5 zb5Var7 = (zb5) this.c.get(i);
                    zb5Var7.c(false);
                    if (zb5Var7.K > 0.0f || elapsedRealtime - zb5Var7.y >= 2000) {
                        this.c.remove(i);
                        this.a.add(zb5Var7);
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
                        z12 |= !(((zb5) obj4).c == null ? z10 : false);
                    }
                    for (int size9 = this.a.size() - 1; size9 >= 0 && z12; size9--) {
                        zb5 zb5Var8 = (zb5) this.a.get(size9);
                        if (zb5Var8.c == null) {
                            this.a.remove(size9);
                            this.b.add(zb5Var8);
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
                    zb5 zb5Var9 = (zb5) obj5;
                    long j6 = j;
                    zb5Var9.c(z10);
                    boolean z14 = zb5Var9.L > 0.0f;
                    ArrayList arrayList5 = arrayList4;
                    float f2 = zb5Var9.K;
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
                    if (!z5 && zb5Var9.c != null && elapsedRealtime - zb5Var9.E < j6) {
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
                    ej6Var = dd2Var.P;
                    if (i4 < ej6Var.m()) {
                        break;
                    }
                    TLRPC.GroupCallParticipant groupCallParticipant4 = (TLRPC.GroupCallParticipant) ej6Var.n(i4);
                    long j8 = ej6Var.j(i4);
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
                    if (((zb5) this.a.get(0)).b != null) {
                        this.G = y57.B1(((zb5) this.a.get(0)).b.a.peer);
                    }
                    if (j3 == j4) {
                        long j9 = this.G;
                        if (j9 != j4 && dd2Var.d.f(j9) != null) {
                            j3 = this.G;
                        } else if (voIPService2.getChat() != null) {
                            j3 = -voIPService2.getChat().id;
                        } else {
                            int i12 = i5;
                            while (true) {
                                if (i12 >= dd2Var.e.size()) {
                                    break;
                                }
                                long B12 = y57.B1(((TLRPC.GroupCallParticipant) dd2Var.e.get(i12)).peer);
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
                        zb5 zb5Var10 = (zb5) obj6;
                        if (zb5Var10.n == null) {
                            zb5Var10.b();
                        }
                        apc apcVar2 = zb5Var10.c;
                        int i13 = (apcVar2 == null || zb5Var10.n == null || !apcVar2.d.c.P || elapsedRealtime - zb5Var10.s >= 1500) ? i5 : i3;
                        apc apcVar3 = zb5Var10.c;
                        if (apcVar3 != null && zb5Var10.n != null && !apcVar3.d.c.P && (ed2Var = zb5Var10.b) != null) {
                            boolean z15 = ed2Var.b;
                            TLRPC.GroupCallParticipant groupCallParticipant5 = ed2Var.a;
                            TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = z15 ? groupCallParticipant5.presentation : groupCallParticipant5.video;
                            if (tL_groupCallParticipantVideo != null && !tL_groupCallParticipantVideo.paused && elapsedRealtime - zb5Var10.E < 1200) {
                                i7 = i3;
                                z3 = (i13 == 0 || i7 != 0) ? i3 : i5;
                                if (zb5Var10.F != z3) {
                                    zb5Var10.F = z3;
                                    zb5Var10.d.setVisibility(z3 != 0 ? 8 : i5);
                                    if (g11.a && zb5Var10.c != null) {
                                        long elapsedRealtime2 = zb5Var10.s == j4 ? -1L : SystemClock.elapsedRealtime() - zb5Var10.s;
                                        StringBuilder sb = new StringBuilder("group call pip: ");
                                        sb.append(zb5Var10.a);
                                        sb.append(z3 != 0 ? " video" : " avatar");
                                        sb.append(", last frame ");
                                        sb.append(elapsedRealtime2);
                                        sb.append(" ms ago, subscribed ");
                                        sb.append(zb5Var10.n != null ? i3 : i5);
                                        sb.append(", rendered ");
                                        sb.append(zb5Var10.c.d.c.P);
                                        yc4.b(sb.toString());
                                    }
                                    zb5Var10.invalidate();
                                }
                                ed2 ed2Var4 = zb5Var10.b;
                                B1 = ed2Var4 == null ? y57.B1(ed2Var4.a.peer) : j3;
                                if (B1 != zb5Var10.G) {
                                    zb5Var10.G = B1;
                                    ce7 s1 = ce7.s1(voIPService2.getAccount());
                                    if (fg3.D(B1)) {
                                        TLRPC.User X1 = s1.X1(Long.valueOf(B1));
                                        str = cec.r(X1);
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
                                    zb5Var10.d.a(chat);
                                    zb5Var10.e.setText(str);
                                }
                                TLRPC.GroupCallParticipant groupCallParticipant6 = (TLRPC.GroupCallParticipant) dd2Var.d.f(B1);
                                z4 = (groupCallParticipant6 != null || dd2Var.P.g(B1, null) == null) ? i5 : i3;
                                n91 n91Var = zb5Var10.d;
                                float f3 = z4 == 0 ? groupCallParticipant6.amplitude : 0.0f;
                                n91Var.w = z4;
                                n91Var.r = Math.min(1.0f, Math.max(0.0f, (f3 * 15.0f) / 80.0f));
                                n91Var.invalidate();
                                if (zb5Var10.H == z4) {
                                    zb5Var10.H = z4;
                                    zb5Var10.invalidate();
                                }
                            }
                        }
                        i7 = i5;
                        if (i13 == 0) {
                        }
                        if (zb5Var10.F != z3) {
                        }
                        ed2 ed2Var42 = zb5Var10.b;
                        if (ed2Var42 == null) {
                        }
                        if (B1 != zb5Var10.G) {
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant62 = (TLRPC.GroupCallParticipant) dd2Var.d.f(B1);
                        if (groupCallParticipant62 != null) {
                        }
                        n91 n91Var2 = zb5Var10.d;
                        if (z4 == 0) {
                        }
                        n91Var2.w = z4;
                        n91Var2.r = Math.min(1.0f, Math.max(0.0f, (f3 * 15.0f) / 80.0f));
                        n91Var2.invalidate();
                        if (zb5Var10.H == z4) {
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
                ej6Var = dd2Var.P;
                if (i4 < ej6Var.m()) {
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
            zb5 zb5Var = (zb5) obj;
            float[] fArr = zb5Var.O;
            int round = Math.round((fArr[2] - fArr[0]) * width);
            float[] fArr2 = zb5Var.O;
            int round2 = Math.round((fArr2[3] - fArr2[1]) * height);
            int max = Math.max(1, round);
            int max2 = Math.max(1, round2);
            float f = zb5Var.K;
            if (f > 0.0f) {
                float f2 = max;
                float f3 = max2;
                if (f2 / f3 > f) {
                    max2 = Math.round(f2 / f);
                } else {
                    max = Math.round(f3 * f);
                }
            }
            if (max != zb5Var.S || max2 != zb5Var.T) {
                zb5Var.S = max;
                zb5Var.T = max2;
                zb5Var.requestLayout();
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
            post(new wb5(this, (byte) 0));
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
