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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yv3 extends tb9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ bw3 f;

    public yv3(bw3 bw3Var, Context context) {
        this.f = bw3Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 1 || i == 3;
    }

    @Override // cc9
    public final int b() {
        return this.f.w;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        bw3 bw3Var = this.f;
        if (i == bw3Var.h) {
            return 1;
        }
        return i == bw3Var.s ? 0 : 3;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        bw3 bw3Var = this.f;
        if (i2 == 0) {
            nqb nqbVar = (nqb) view;
            if (i == bw3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = bw3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) ue6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) ue6.M0(2131751168, null));
                }
                if (wja.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) gl.T2(ue6.M0(2131742416, null)));
                }
                nqbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                ag5 ag5Var = (ag5) view;
                Long l = (Long) bw3Var.e.get(i - bw3Var.n);
                long longValue = l.longValue();
                if (bh3.D(longValue)) {
                    ag5Var.e(bw3Var.getMessagesController().X1(l), null, null, i != bw3Var.r - 1);
                    return;
                } else {
                    ag5Var.e(bw3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != bw3Var.r - 1);
                    return;
                }
            }
            return;
        }
        xpb xpbVar = (xpb) view;
        xpbVar.g(-1, etb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = etb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.x(xpbVar, drawable, i4, null, mode);
        cub.x(xpbVar, drawable2, etb.k7, null, mode);
        xpbVar.p(ue6.M0(2131745383, null), new co2(drawable, drawable2), bw3Var.n != -1);
        xpbVar.getImageView().setPadding(0, gl.M(7.0f), 0, 0);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout nqbVar = new nqb(context);
            cub.Z(nqbVar, context, R.drawable.greydivider_bottom, etb.b7);
            frameLayout = nqbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout ag5Var = new ag5(context, 0, 0, false);
                ImageView k = nf4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                ag5Var.setTag(R.id.object_tag, k);
                ag5Var.addView(k, vxe.d(40, -1.0f, (ue6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, ag5Var, b));
                cub.s(k, etb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = ag5Var;
            } else {
                bw3 bw3Var = this.f;
                aw3 aw3Var = new aw3(bw3Var, context);
                bw3Var.f = aw3Var;
                frameLayout = aw3Var;
            }
        } else {
            FrameLayout xpbVar = new xpb(context);
            cub.h(etb.d6, null, xpbVar);
            frameLayout = xpbVar;
        }
        return new eb9(frameLayout);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i == 3 || i == 1) {
            cub.h(etb.d6, null, zc9Var.a);
        }
    }
}
