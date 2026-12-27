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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x40 extends no9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public v40 f;
    public boolean h;
    public final /* synthetic */ y40 n;

    public x40(y40 y40Var, Activity activity) {
        this.n = y40Var;
        this.c = activity;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return (this.n.n2 && pp9Var.b() == 0) ? false : true;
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
            jv3 jv3Var = Utilities.g;
            v40 v40Var = new v40(this, str, (byte) 0);
            this.f = v40Var;
            jv3Var.c(v40Var, 300L);
        }
    }

    @Override // to9
    public final int b() {
        int size;
        y40 y40Var = this.n;
        boolean z = y40Var.n2;
        if (y40Var.o1) {
            size = this.d.size();
        } else {
            if (y40Var.p2.size() <= 1) {
                return 0;
            }
            size = y40Var.p2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // to9
    public final int d(int i) {
        return (this.n.n2 && i == 0) ? 1 : 0;
    }

    @Override // to9
    public final void f() {
        super.f();
        y40 y40Var = this.n;
        View view = y40Var.n1;
        g40 g40Var = y40Var.q1;
        final byte b = 1;
        if ((y40Var.p2.size() > 1) != this.h) {
            boolean z = y40Var.p2.size() > 1;
            this.h = z;
            if (z) {
                g40Var.setVisibility(0);
                g40Var.setTranslationY(an.q.y);
                g40Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: u40
                    public final /* synthetic */ x40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        x40 x40Var = this.b;
                        switch (b2) {
                            case 0:
                                x40Var.n.b.invalidate();
                                break;
                            default:
                                x40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(d93.h).start();
            } else {
                g40Var.animate().translationY(an.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: u40
                    public final /* synthetic */ x40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        x40 x40Var = this.b;
                        switch (b2) {
                            case 0:
                                x40Var.n.b.invalidate();
                                break;
                            default:
                                x40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(d93.h).withEndAction(new f00(this, (byte) 7)).start();
            }
        }
        int size = y40Var.p2.size();
        b40 b40Var = y40Var.w1;
        if (size > 1) {
            qsd.h(ord.Aj, y40Var.K0, b40Var);
            view.setVisibility(0);
            g40Var.setPadding(0, g40Var.getPaddingTop(), 0, an.M(231.0f));
        } else {
            qsd.h(ord.Aj, y40Var.K0, b40Var);
            view.setVisibility(0);
            g40Var.setPadding(0, g40Var.getPaddingTop(), 0, 0);
        }
        y40Var.t1.setVisibility((y40Var.p1 && y40Var.s1.b() == 0) ? (byte) 0 : (byte) 8);
        y40Var.P0();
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        vh7 vh7Var;
        boolean z;
        y40 y40Var = this.n;
        if (y40Var.n2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        z40 z40Var = (z40) pp9Var.a;
        byte b = 1;
        if (y40Var.o1) {
            vh7Var = (vh7) this.d.get(i);
        } else if (y40Var.o2 == null ? !pxa.K0 : pxa.K0) {
            ArrayList arrayList = y40Var.p2;
            vh7Var = (vh7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            vh7Var = (vh7) y40Var.p2.get(i);
        }
        if (vh7Var != null) {
            vh7Var.Y5(this.e, true);
        }
        h8 h8Var = y40Var.E0() ? new h8(this, z40Var, b) : null;
        qsd.h(ord.b5, y40Var.K0, z40Var);
        boolean E0 = y40Var.E0();
        b0 b0Var = (y40Var.E0() || y40Var.r2 || vh7Var.i1() <= 0) ? null : new b0(this, z40Var, vh7Var, (byte) 10);
        RadialProgress2 radialProgress2 = z40Var.L;
        ImageView imageView = z40Var.w;
        z40Var.x = vh7Var;
        if (z40Var.y != z) {
            z40Var.invalidate();
        }
        z40Var.y = z;
        imageView.setImageResource(E0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((E0 || b0Var != null) ? 0 : 8);
        imageView.setOnClickListener(b0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document I0 = vh7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? hk4.y(I0.thumbs, 90, false, null, false) : null;
        if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, vh7Var);
        } else {
            String v0 = vh7Var.v0(true);
            if (TextUtils.isEmpty(v0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(v0);
            }
        }
        z40Var.requestLayout();
        z40Var.b(false, false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new yn9(new z40(MediaController.x().G0 == null ? 0 : 1, this.n.K0, activity));
        }
        ga2 ga2Var = new ga2(activity, (byte) 3);
        ga2Var.setTag(-33024);
        return new yn9(ga2Var);
    }
}
