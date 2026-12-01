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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zv3 extends sb9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ cw3 f;

    public zv3(cw3 cw3Var, Context context) {
        this.f = cw3Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 1 || i == 3;
    }

    @Override // bc9
    public final int b() {
        return this.f.w;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        cw3 cw3Var = this.f;
        if (i == cw3Var.h) {
            return 1;
        }
        return i == cw3Var.s ? 0 : 3;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        cw3 cw3Var = this.f;
        if (i2 == 0) {
            lqb lqbVar = (lqb) view;
            if (i == cw3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = cw3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131751168, null));
                }
                if (vja.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) gl.T2(ve6.M0(2131742421, null)));
                }
                lqbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                bg5 bg5Var = (bg5) view;
                Long l = (Long) cw3Var.e.get(i - cw3Var.n);
                long longValue = l.longValue();
                if (bh3.D(longValue)) {
                    bg5Var.e(cw3Var.getMessagesController().X1(l), null, null, i != cw3Var.r - 1);
                    return;
                } else {
                    bg5Var.e(cw3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != cw3Var.r - 1);
                    return;
                }
            }
            return;
        }
        vpb vpbVar = (vpb) view;
        vpbVar.g(-1, ctb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = ctb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.x(vpbVar, drawable, i4, null, mode);
        aub.x(vpbVar, drawable2, ctb.k7, null, mode);
        vpbVar.p(ve6.M0(2131745388, null), new co2(drawable, drawable2), cw3Var.n != -1);
        vpbVar.getImageView().setPadding(0, gl.M(7.0f), 0, 0);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout lqbVar = new lqb(context);
            aub.Z(lqbVar, context, R.drawable.greydivider_bottom, ctb.b7);
            frameLayout = lqbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout bg5Var = new bg5(context, 0, 0, false);
                ImageView k = of4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                bg5Var.setTag(R.id.object_tag, k);
                bg5Var.addView(k, uxe.d(40, -1.0f, (ve6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, bg5Var, b));
                aub.s(k, ctb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = bg5Var;
            } else {
                cw3 cw3Var = this.f;
                bw3 bw3Var = new bw3(cw3Var, context);
                cw3Var.f = bw3Var;
                frameLayout = bw3Var;
            }
        } else {
            FrameLayout vpbVar = new vpb(context);
            aub.h(ctb.d6, null, vpbVar);
            frameLayout = vpbVar;
        }
        return new db9(frameLayout);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 3 || i == 1) {
            aub.h(ctb.d6, null, yc9Var.a);
        }
    }
}
