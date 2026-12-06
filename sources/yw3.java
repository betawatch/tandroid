// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yw3 extends be9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ bx3 f;

    public yw3(bx3 bx3Var, Context context) {
        this.f = bx3Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 1 || i == 3;
    }

    @Override // ie9
    public final int b() {
        return this.f.w;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        bx3 bx3Var = this.f;
        if (i == bx3Var.h) {
            return 1;
        }
        return i == bx3Var.s ? 0 : 3;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        bx3 bx3Var = this.f;
        if (i2 == 0) {
            atb atbVar = (atb) view;
            if (i == bx3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = bx3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131751170, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131751169, null));
                }
                if (fma.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ul.U2(fg6.M0(2131742371, null)));
                }
                atbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                jh5 jh5Var = (jh5) view;
                Long l = (Long) bx3Var.e.get(i - bx3Var.n);
                long longValue = l.longValue();
                if (ai3.D(longValue)) {
                    jh5Var.e(bx3Var.getMessagesController().X1(l), null, null, i != bx3Var.r - 1);
                    return;
                } else {
                    jh5Var.e(bx3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != bx3Var.r - 1);
                    return;
                }
            }
            return;
        }
        ksb ksbVar = (ksb) view;
        ksbVar.g(-1, svb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = svb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.x(ksbVar, drawable, i4, null, mode);
        qwb.x(ksbVar, drawable2, svb.k7, null, mode);
        ksbVar.p(fg6.M0(2131745341, null), new uo2(drawable, drawable2), bx3Var.n != -1);
        ksbVar.getImageView().setPadding(0, ul.M(7.0f), 0, 0);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout atbVar = new atb(context);
            qwb.Z(atbVar, context, R.drawable.greydivider_bottom, svb.b7);
            frameLayout = atbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout jh5Var = new jh5(context, 0, 0, false);
                ImageView k = xg4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                jh5Var.setTag(R.id.object_tag, k);
                jh5Var.addView(k, n0f.d(40, -1.0f, (fg6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, jh5Var, b));
                qwb.s(k, svb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = jh5Var;
            } else {
                bx3 bx3Var = this.f;
                ax3 ax3Var = new ax3(bx3Var, context);
                bx3Var.f = ax3Var;
                frameLayout = ax3Var;
            }
        } else {
            FrameLayout ksbVar = new ksb(context);
            qwb.h(svb.d6, null, ksbVar);
            frameLayout = ksbVar;
        }
        return new md9(frameLayout);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 3 || i == 1) {
            qwb.h(svb.d6, null, ef9Var.a);
        }
    }
}
