// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y30 extends an9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public w30 f;
    public boolean h;
    public final /* synthetic */ z30 n;

    public y30(z30 z30Var, Activity activity) {
        this.n = z30Var;
        this.c = activity;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return (this.n.n2 && co9Var.b() == 0) ? false : true;
    }

    public final void E(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (str == null) {
            this.e = null;
            this.d.clear();
            f();
        } else {
            iu3 iu3Var = Utilities.g;
            w30 w30Var = new w30(this, str, (byte) 0);
            this.f = w30Var;
            iu3Var.c(w30Var, 300L);
        }
    }

    @Override // gn9
    public final int b() {
        int size;
        z30 z30Var = this.n;
        boolean z = z30Var.n2;
        if (z30Var.o1) {
            size = this.d.size();
        } else {
            if (z30Var.p2.size() <= 1) {
                return 0;
            }
            size = z30Var.p2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // gn9
    public final int d(int i) {
        return (this.n.n2 && i == 0) ? 1 : 0;
    }

    @Override // gn9
    public final void f() {
        super.f();
        z30 z30Var = this.n;
        View view = z30Var.n1;
        h30 h30Var = z30Var.q1;
        final byte b = 1;
        if ((z30Var.p2.size() > 1) != this.h) {
            boolean z = z30Var.p2.size() > 1;
            this.h = z;
            if (z) {
                h30Var.setVisibility(0);
                h30Var.setTranslationY(cm.q.y);
                h30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v30
                    public final /* synthetic */ y30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        y30 y30Var = this.b;
                        switch (b2) {
                            case 0:
                                y30Var.n.b.invalidate();
                                break;
                            default:
                                y30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(i83.h).start();
            } else {
                h30Var.animate().translationY(cm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v30
                    public final /* synthetic */ y30 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        y30 y30Var = this.b;
                        switch (b2) {
                            case 0:
                                y30Var.n.b.invalidate();
                                break;
                            default:
                                y30Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(i83.h).withEndAction(new a00(this, (byte) 5)).start();
            }
        }
        int size = z30Var.p2.size();
        c30 c30Var = z30Var.w1;
        if (size > 1) {
            m7c.h(j6c.Aj, z30Var.K0, c30Var);
            view.setVisibility(0);
            h30Var.setPadding(0, h30Var.getPaddingTop(), 0, cm.M(231.0f));
        } else {
            m7c.h(j6c.Aj, z30Var.K0, c30Var);
            view.setVisibility(0);
            h30Var.setPadding(0, h30Var.getPaddingTop(), 0, 0);
        }
        z30Var.t1.setVisibility((z30Var.p1 && z30Var.s1.b() == 0) ? (byte) 0 : (byte) 8);
        z30Var.O0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if ((r11 + 1) < r9.d.size()) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005f, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x005d, code lost:
    
        if (((r0.p2.size() - r11) - 2) >= 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0043, code lost:
    
        if ((r11 + 1) < r0.p2.size()) goto L24;
     */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        ug7 ug7Var;
        boolean z;
        z30 z30Var = this.n;
        if (z30Var.n2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        a40 a40Var = (a40) co9Var.a;
        byte b = 1;
        if (z30Var.o1) {
            ug7Var = (ug7) this.d.get(i);
        } else if (z30Var.o2 == null ? !hwa.K0 : hwa.K0) {
            ArrayList arrayList = z30Var.p2;
            ug7Var = (ug7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            ug7Var = (ug7) z30Var.p2.get(i);
        }
        if (ug7Var != null) {
            ug7Var.R5(this.e, true);
        }
        h8 h8Var = z30Var.D0() ? new h8(this, a40Var, b) : null;
        m7c.h(j6c.b5, z30Var.K0, a40Var);
        boolean D0 = z30Var.D0();
        b0 b0Var = (z30Var.D0() || z30Var.r2 || ug7Var.f1() <= 0) ? null : new b0(this, a40Var, ug7Var, (byte) 10);
        RadialProgress2 radialProgress2 = a40Var.L;
        ImageView imageView = a40Var.w;
        a40Var.x = ug7Var;
        if (a40Var.y != z) {
            a40Var.invalidate();
        }
        a40Var.y = z;
        imageView.setImageResource(D0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((D0 || b0Var != null) ? 0 : 8);
        imageView.setOnClickListener(b0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document F0 = ug7Var.F0();
        TLRPC.PhotoSize x = F0 != null ? kj4.x(F0.thumbs, 90, false, null, false) : null;
        if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(x, F0, ug7Var);
        } else {
            String u0 = ug7Var.u0(true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(u0);
            }
        }
        a40Var.requestLayout();
        a40Var.b(false, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new lm9(new a40(MediaController.x().G0 == null ? 0 : 1, this.n.K0, activity));
        }
        q92 q92Var = new q92(activity, (byte) 3);
        q92Var.setTag(-33024);
        return new lm9(q92Var);
    }
}
