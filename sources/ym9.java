// default package

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn9 b;

    public /* synthetic */ ym9(bn9 bn9Var, byte b) {
        this.a = b;
        this.b = bn9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        mk0 mk0Var;
        mk0 mk0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final byte b2 = 1;
        final bn9 bn9Var = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = bn9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (bn9Var.O != null && bn9Var.a != null) {
                    List o = bn9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final v27 v27Var = (v27) o.get(indexOf);
                        jw5 N = bn9Var.O.a.p3.N((View) arrayList.get(indexOf));
                        if (v27Var.n) {
                            i = R.drawable.msg_spoiler_off;
                            i2 = 2131751387;
                        } else {
                            i = R.drawable.msg_spoiler;
                            i2 = 2131751111;
                        }
                        N.b(i, xd6.M0(i2, null), new Runnable() { // from class: zm9
                            @Override // java.lang.Runnable
                            public final void run() {
                                mk0 mk0Var3;
                                mk0 mk0Var4;
                                byte b4 = b3;
                                v27 v27Var2 = v27Var;
                                bn9 bn9Var2 = bn9Var;
                                switch (b4) {
                                    case 0:
                                        xl9 xl9Var = bn9Var2.O;
                                        if (xl9Var != null && (mk0Var3 = bn9Var2.a) != null) {
                                            em9 em9Var = xl9Var.a;
                                            rk9 rk9Var = em9Var.R3;
                                            if (rk9Var != null) {
                                                rk9Var.d();
                                            }
                                            v27Var2.n = !v27Var2.n;
                                            TL_iv.PageBlock M3 = em9.M3(mk0Var3, v27Var2);
                                            if (M3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) M3).spoiler = v27Var2.n;
                                            } else if (M3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) M3).spoiler = v27Var2.n;
                                            }
                                            em9Var.r4(mk0Var3);
                                            rk9 rk9Var2 = em9Var.R3;
                                            if (rk9Var2 != null) {
                                                rk9Var2.h();
                                            }
                                            em9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        xl9 xl9Var2 = bn9Var2.O;
                                        if (xl9Var2 != null && (mk0Var4 = bn9Var2.a) != null) {
                                            xl9Var2.a.q2(mk0Var4, v27Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, false);
                        N.b(R.drawable.msg_delete, xd6.M0(2131751555, null), new Runnable() { // from class: zm9
                            @Override // java.lang.Runnable
                            public final void run() {
                                mk0 mk0Var3;
                                mk0 mk0Var4;
                                byte b4 = b2;
                                v27 v27Var2 = v27Var;
                                bn9 bn9Var2 = bn9Var;
                                switch (b4) {
                                    case 0:
                                        xl9 xl9Var = bn9Var2.O;
                                        if (xl9Var != null && (mk0Var3 = bn9Var2.a) != null) {
                                            em9 em9Var = xl9Var.a;
                                            rk9 rk9Var = em9Var.R3;
                                            if (rk9Var != null) {
                                                rk9Var.d();
                                            }
                                            v27Var2.n = !v27Var2.n;
                                            TL_iv.PageBlock M3 = em9.M3(mk0Var3, v27Var2);
                                            if (M3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) M3).spoiler = v27Var2.n;
                                            } else if (M3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) M3).spoiler = v27Var2.n;
                                            }
                                            em9Var.r4(mk0Var3);
                                            rk9 rk9Var2 = em9Var.R3;
                                            if (rk9Var2 != null) {
                                                rk9Var2.h();
                                            }
                                            em9Var.p3.onContentChanged();
                                            break;
                                        }
                                        break;
                                    default:
                                        xl9 xl9Var2 = bn9Var2.O;
                                        if (xl9Var2 != null && (mk0Var4 = bn9Var2.a) != null) {
                                            xl9Var2.a.q2(mk0Var4, v27Var2);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, true);
                        N.d0(0.0f, -hl.M(38.0f));
                        if (bn9Var.I) {
                            N.u = false;
                            N.v = true;
                            N.s = (short) 0;
                        }
                        N.c0();
                        break;
                    }
                }
                break;
            case 1:
                xl9 xl9Var = bn9Var.O;
                if (xl9Var != null && (mk0Var = bn9Var.a) != null) {
                    em9 em9Var = xl9Var.a;
                    em9Var.j4 = mk0Var;
                    em9Var.p3.f(0);
                    break;
                }
                break;
            default:
                xl9 xl9Var2 = bn9Var.O;
                if (xl9Var2 != null && (mk0Var2 = bn9Var.a) != null) {
                    em9 em9Var2 = xl9Var2.a;
                    if (em9.A3(mk0Var2.b)) {
                        rk9 rk9Var = em9Var2.R3;
                        if (rk9Var != null) {
                            rk9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> f3 = em9.f3(mk0Var2.b);
                        TL_iv.PageBlock pageBlock = mk0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (f3 == null) {
                                f3 = new ArrayList<>();
                            }
                            pageblockcollage.items = f3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (f3 == null) {
                                f3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = f3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        mk0Var2.b = pageblockslideshow;
                        rk9 rk9Var2 = em9Var2.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.h();
                        }
                        View F1 = em9Var2.F1(mk0Var2);
                        if (F1 instanceof bn9) {
                            bn9 bn9Var2 = (bn9) F1;
                            ValueAnimator valueAnimator = bn9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                bn9Var2.j0 = null;
                            }
                            if (bn9Var2.getParent() != null) {
                                bn9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = bn9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                bn9Var2.i0 = null;
                            }
                            bn9Var2.a0 = 0;
                            bn9Var2.b0 = 0.0f;
                            bn9Var2.q(true);
                            bn9Var2.requestLayout();
                            bn9Var2.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
