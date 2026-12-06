// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yc4 extends xfc {
    static {
        xfc.h(new yc4());
    }

    public static yfc i(zc4 zc4Var) {
        yfc L = yfc.L(yc4.class);
        L.H = zc4Var;
        StringBuilder sb = new StringBuilder(zc4Var.b);
        sb.append('|');
        sb.append(zc4Var.d);
        sb.append('|');
        sb.append((CharSequence) zc4Var.c);
        sb.append("|null|");
        sb.append(zc4Var.g);
        sb.append('|');
        sb.append(zc4Var.h != null);
        ArrayList arrayList = zc4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xc4 xc4Var = (xc4) obj;
            sb.append('|');
            sb.append(xc4Var.a);
            sb.append(zc4Var.j.contains(xc4Var.a) ? '+' : '-');
        }
        ArrayList arrayList2 = zc4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((vc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        sb.append(zc4Var.m != null);
        L.I = sb.toString();
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        Boolean bool;
        bd4 bd4Var = (bd4) view;
        zc4 zc4Var = (zc4) yfcVar.H;
        View view2 = bd4.P;
        zc4 zc4Var2 = bd4Var.L;
        ?? r3 = 0;
        byte b = 1;
        boolean z2 = zc4Var2 != null && zc4Var2.a.equals(zc4Var.a);
        boolean z3 = z2 && !TextUtils.equals(bd4Var.M, zc4Var.b);
        if (!z2 || (zc4Var.m == null && (bd4Var.G < 1.0f || bd4Var.J != null))) {
            ValueAnimator valueAnimator = bd4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                bd4Var.J.cancel();
                bd4Var.J = null;
            }
            if (bd4Var.G < 1.0f) {
                bd4Var.G = 1.0f;
                for (int i = 0; i < bd4Var.getChildCount(); i++) {
                    bd4Var.getChildAt(i).setAlpha(1.0f);
                }
                bd4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = bd4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i2 = 0; i2 < bd4Var.getChildCount(); i2++) {
                bd4Var.getChildAt(i2).setAlpha(1.0f);
                bd4Var.getChildAt(i2).setTranslationY(0.0f);
            }
        }
        bd4Var.L = zc4Var;
        if (z3) {
            bd4Var.M = zc4Var.b;
            dy3 dy3Var = new dy3(bd4Var, (byte) 15);
            if (!bd4Var.isAttachedToWindow() || bd4Var.getHeight() == 0) {
                ValueAnimator valueAnimator3 = bd4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                dy3Var.run();
            } else {
                ValueAnimator valueAnimator4 = bd4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                    bd4Var.K.cancel();
                }
                int height = bd4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                bd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new dc4(bd4Var, b));
                ofFloat.addListener(new uc4(bd4Var, height, dy3Var, r3));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(n63.g);
                ofFloat.start();
            }
        } else if (!z2 || bd4Var.M == null) {
            bd4Var.M = zc4Var.b;
            bd4Var.a(zc4Var);
        } else {
            TextView textView = bd4Var.c;
            ArrayList arrayList = bd4Var.e;
            ArrayList arrayList2 = zc4Var.i;
            ArrayList arrayList3 = zc4Var.l;
            int size = arrayList2.size();
            ?? r13 = bd4Var.d;
            int i3 = 0;
            boolean z4 = size == r13.size() && arrayList3.size() == arrayList.size();
            while (true) {
                if (!z4) {
                    HashSet hashSet = new HashSet();
                    int size2 = r13.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = r13.get(i4);
                        i4++;
                        wc4 wc4Var = (wc4) obj;
                        if (wc4Var.getTag() instanceof String) {
                            hashSet.add((String) wc4Var.getTag());
                        }
                    }
                    int height2 = bd4Var.getHeight();
                    bd4Var.a(zc4Var);
                    if (bd4Var.isAttachedToWindow() && height2 > 0 && bd4Var.J == null) {
                        int size3 = r13.size();
                        while (r3 < size3) {
                            Object obj2 = r13.get(r3);
                            r3++;
                            wc4 wc4Var2 = (wc4) obj2;
                            if (!hashSet.contains(wc4Var2.getTag())) {
                                wc4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = bd4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        bd4Var.H = height2;
                        bd4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bd4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new zk(bd4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ji2(bd4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(n63.h);
                        ofFloat2.start();
                    }
                } else if (i3 < r13.size()) {
                    boolean z5 = TextUtils.equals((String) ((wc4) r13.get(i3)).getTag(), ((xc4) arrayList2.get(i3)).a) && TextUtils.equals(((wc4) r13.get(i3)).getText().toString(), ((xc4) arrayList2.get(i3)).b.toString());
                    i3++;
                    z4 = z5;
                } else {
                    if (!TextUtils.equals(textView.getText(), zc4Var.c)) {
                        String str = zc4Var.c;
                        textView.animate().cancel();
                        textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new h24(bd4Var, str, (byte) 14)).start();
                    }
                    View view3 = bd4Var.h;
                    if ((view3 instanceof nc4) && (bool = zc4Var.f) != null) {
                        nc4 nc4Var = (nc4) view3;
                        boolean booleanValue = bool.booleanValue();
                        if (booleanValue != nc4Var.a) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            if (nc4Var.isAttachedToWindow()) {
                                nc4Var.b = nc4Var.a;
                                nc4Var.c = nc4Var.s;
                                nc4Var.d = uptimeMillis;
                            } else {
                                nc4Var.d = -1L;
                            }
                            nc4Var.a = booleanValue;
                            nc4Var.s = uptimeMillis;
                            nc4Var.invalidate();
                        }
                    }
                    bd4Var.setSubtitle(null);
                    bd4Var.setClose(zc4Var.h);
                    for (int i5 = 0; i5 < r13.size(); i5++) {
                        ((wc4) r13.get(i5)).a(zc4Var.j.contains(((xc4) arrayList2.get(i5)).a), true);
                    }
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        ad4 ad4Var = (ad4) arrayList.get(i6);
                        vc4 vc4Var = (vc4) arrayList3.get(i6);
                        if (!TextUtils.equals(ad4Var.getText(), vc4Var.a)) {
                            ad4Var.setText(vc4Var.a);
                        }
                        ad4Var.setEnabled(true);
                    }
                }
            }
        }
        Runnable runnable = zc4Var.m;
        if (runnable == null || bd4Var.J != null) {
            return;
        }
        if (!bd4Var.isAttachedToWindow() || bd4Var.getHeight() == 0) {
            runnable.run();
            return;
        }
        h24 h24Var = new h24(new boolean[1], runnable, (byte) 15);
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        bd4Var.J = ofFloat3;
        ofFloat3.addUpdateListener(new zk(bd4Var, h24Var, (byte) 17));
        bd4Var.J.addListener(new ji2(h24Var, (byte) 23));
        bd4Var.J.setDuration(380L);
        bd4Var.J.setInterpolator(n63.h);
        bd4Var.J.start();
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return TextUtils.equals((String) yfcVar.I, (String) yfcVar2.I);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new bd4(i, nvbVar, context);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return ((zc4) yfcVar.H).a.equals(((zc4) yfcVar2.H).a);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
