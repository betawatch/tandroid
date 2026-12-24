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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z40 extends to9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public x40 f;
    public boolean h;
    public final /* synthetic */ a50 n;

    public z40(a50 a50Var, Activity activity) {
        this.n = a50Var;
        this.c = activity;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return (this.n.n2 && vp9Var.b() == 0) ? false : true;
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
            pv3 pv3Var = Utilities.g;
            x40 x40Var = new x40(this, str, (byte) 0);
            this.f = x40Var;
            pv3Var.c(x40Var, 300L);
        }
    }

    @Override // zo9
    public final int b() {
        int size;
        a50 a50Var = this.n;
        boolean z = a50Var.n2;
        if (a50Var.o1) {
            size = this.d.size();
        } else {
            if (a50Var.p2.size() <= 1) {
                return 0;
            }
            size = a50Var.p2.size();
        }
        return size + (z ? 1 : 0);
    }

    @Override // zo9
    public final int d(int i) {
        return (this.n.n2 && i == 0) ? 1 : 0;
    }

    @Override // zo9
    public final void f() {
        super.f();
        a50 a50Var = this.n;
        View view = a50Var.n1;
        i40 i40Var = a50Var.q1;
        final byte b = 1;
        if ((a50Var.p2.size() > 1) != this.h) {
            boolean z = a50Var.p2.size() > 1;
            this.h = z;
            if (z) {
                i40Var.setVisibility(0);
                i40Var.setTranslationY(cn.q.y);
                i40Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w40
                    public final /* synthetic */ z40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = r2;
                        z40 z40Var = this.b;
                        switch (b2) {
                            case 0:
                                z40Var.n.b.invalidate();
                                break;
                            default:
                                z40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(m93.h).start();
            } else {
                i40Var.animate().translationY(cn.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w40
                    public final /* synthetic */ z40 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        z40 z40Var = this.b;
                        switch (b2) {
                            case 0:
                                z40Var.n.b.invalidate();
                                break;
                            default:
                                z40Var.n.b.invalidate();
                                break;
                        }
                    }
                }).setDuration(420L).setInterpolator(m93.h).withEndAction(new h00(this, (byte) 7)).start();
            }
        }
        int size = a50Var.p2.size();
        d40 d40Var = a50Var.w1;
        if (size > 1) {
            n9c.h(l8c.Aj, a50Var.K0, d40Var);
            view.setVisibility(0);
            i40Var.setPadding(0, i40Var.getPaddingTop(), 0, cn.M(231.0f));
        } else {
            n9c.h(l8c.Aj, a50Var.K0, d40Var);
            view.setVisibility(0);
            i40Var.setPadding(0, i40Var.getPaddingTop(), 0, 0);
        }
        a50Var.t1.setVisibility((a50Var.p1 && a50Var.s1.b() == 0) ? (byte) 0 : (byte) 8);
        a50Var.P0();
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        fi7 fi7Var;
        boolean z;
        a50 a50Var = this.n;
        if (a50Var.n2) {
            if (i == 0) {
                return;
            } else {
                i--;
            }
        }
        b50 b50Var = (b50) vp9Var.a;
        byte b = 1;
        if (a50Var.o1) {
            fi7Var = (fi7) this.d.get(i);
        } else if (a50Var.o2 == null ? !yxa.K0 : yxa.K0) {
            ArrayList arrayList = a50Var.p2;
            fi7Var = (fi7) arrayList.get((arrayList.size() - i) - 1);
        } else {
            fi7Var = (fi7) a50Var.p2.get(i);
        }
        if (fi7Var != null) {
            fi7Var.Y5(this.e, true);
        }
        h8 h8Var = a50Var.E0() ? new h8(this, b50Var, b) : null;
        n9c.h(l8c.b5, a50Var.K0, b50Var);
        boolean E0 = a50Var.E0();
        b0 b0Var = (a50Var.E0() || a50Var.r2 || fi7Var.i1() <= 0) ? null : new b0(this, b50Var, fi7Var, (byte) 10);
        RadialProgress2 radialProgress2 = b50Var.L;
        ImageView imageView = b50Var.w;
        b50Var.x = fi7Var;
        if (b50Var.y != z) {
            b50Var.invalidate();
        }
        b50Var.y = z;
        imageView.setImageResource(E0 ? R.drawable.list_reorder : R.drawable.ic_ab_other);
        imageView.setVisibility((E0 || b0Var != null) ? 0 : 8);
        imageView.setOnClickListener(b0Var);
        imageView.setOnTouchListener(h8Var);
        TLRPC.Document I0 = fi7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? ok4.y(I0.thumbs, 90, false, null, false) : null;
        if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
            radialProgress2.h(y, I0, fi7Var);
        } else {
            String v0 = fi7Var.v0(true);
            if (TextUtils.isEmpty(v0)) {
                radialProgress2.h(null, null, null);
            } else {
                radialProgress2.g(v0);
            }
        }
        b50Var.requestLayout();
        b50Var.b(false, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        if (i != 1) {
            return new eo9(new b50(MediaController.x().G0 == null ? 0 : 1, this.n.K0, activity));
        }
        na2 na2Var = new na2(activity, (byte) 3);
        na2Var.setTag(-33024);
        return new eo9(na2Var);
    }
}
