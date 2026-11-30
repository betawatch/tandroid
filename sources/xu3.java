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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xu3 extends k99 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ av3 f;

    public xu3(av3 av3Var, Context context) {
        this.f = av3Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 1 || i == 3;
    }

    @Override // r99
    public final int b() {
        return this.f.w;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        av3 av3Var = this.f;
        if (i == av3Var.h) {
            return 1;
        }
        return i == av3Var.s ? 0 : 3;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        av3 av3Var = this.f;
        if (i2 == 0) {
            xnb xnbVar = (xnb) view;
            if (i == av3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = av3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131751168, null));
                }
                if (kha.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) gl.T2(sc6.M0(2131742494, null)));
                }
                xnbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                zd5 zd5Var = (zd5) view;
                Long l = (Long) av3Var.e.get(i - av3Var.n);
                long longValue = l.longValue();
                if (fg3.D(longValue)) {
                    zd5Var.e(av3Var.getMessagesController().X1(l), null, null, i != av3Var.r - 1);
                    return;
                } else {
                    zd5Var.e(av3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != av3Var.r - 1);
                    return;
                }
            }
            return;
        }
        hnb hnbVar = (hnb) view;
        hnbVar.g(-1, pqb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = pqb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.x(hnbVar, drawable, i4, null, mode);
        nrb.x(hnbVar, drawable2, pqb.k7, null, mode);
        hnbVar.p(sc6.M0(2131745388, null), new in2(drawable, drawable2), av3Var.n != -1);
        hnbVar.getImageView().setPadding(0, gl.M(7.0f), 0, 0);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout xnbVar = new xnb(context);
            nrb.Z(xnbVar, context, R.drawable.greydivider_bottom, pqb.b7);
            frameLayout = xnbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout zd5Var = new zd5(context, 0, 0, false);
                ImageView k = me4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                zd5Var.setTag(R.id.object_tag, k);
                zd5Var.addView(k, que.d(40, -1.0f, (sc6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, zd5Var, b));
                nrb.s(k, pqb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = zd5Var;
            } else {
                av3 av3Var = this.f;
                zu3 zu3Var = new zu3(av3Var, context);
                av3Var.f = zu3Var;
                frameLayout = zu3Var;
            }
        } else {
            FrameLayout hnbVar = new hnb(context);
            nrb.h(pqb.d6, null, hnbVar);
            frameLayout = hnbVar;
        }
        return new v89(frameLayout);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int i = na9Var.f;
        if (i == 3 || i == 1) {
            nrb.h(pqb.d6, null, na9Var.a);
        }
    }
}
