// default package

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class vp0 extends c21 {
    public final atb a;
    public final tp0 b;
    public final up0 c;
    public final TextView d;
    public final TextView e;
    public wp0 f;
    public int h;

    public vp0(Context context, atb atbVar) {
        super(context, atbVar);
        this.h = 0;
        this.a = atbVar;
        tp0 tp0Var = new tp0(gl.M(10.0f));
        tp0Var.a.setColor(etb.v0(etb.wj, atbVar));
        this.b = tp0Var;
        setBackground(tp0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        up0 up0Var = new up0(context, imageView);
        this.c = up0Var;
        imageView.setImageDrawable(up0Var);
        addView(imageView, vxe.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, vxe.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = etb.yj;
        cub.X(textView, i, atbVar);
        textView.setTypeface(gl.o());
        TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        cub.X(m, i, atbVar);
        linearLayout.addView(m, vxe.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((b21) null);
                return;
            }
            atb atbVar = this.a;
            final byte b = 1;
            if (i == 1) {
                f31 f31Var = new f31(atbVar, getContext(), true);
                f31Var.e(ue6.M0(2131753059, null));
                final byte b2 = 0;
                f31Var.b = new Runnable(this) { // from class: sp0
                    public final /* synthetic */ vp0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        vp0 vp0Var = this.b;
                        switch (b3) {
                            case 0:
                                h31 bulletin = vp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                wp0 wp0Var = vp0Var.f;
                                if (wp0Var != null) {
                                    wp0Var.a();
                                    break;
                                }
                                break;
                            default:
                                h31 bulletin2 = vp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                wp0 wp0Var2 = vp0Var.f;
                                if (wp0Var2 != null && (file = wp0Var2.d) != null && file.exists()) {
                                    File file2 = wp0Var2.d;
                                    gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    f31Var.d = getBulletin();
                }
                setButton(f31Var);
                return;
            }
            if (i == 2) {
                f31 f31Var2 = new f31(atbVar, getContext(), true);
                f31Var2.e(ue6.M0(2131753058, null));
                f31Var2.b = new Runnable(this) { // from class: sp0
                    public final /* synthetic */ vp0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        vp0 vp0Var = this.b;
                        switch (b3) {
                            case 0:
                                h31 bulletin = vp0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                wp0 wp0Var = vp0Var.f;
                                if (wp0Var != null) {
                                    wp0Var.a();
                                    break;
                                }
                                break;
                            default:
                                h31 bulletin2 = vp0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                wp0 wp0Var2 = vp0Var.f;
                                if (wp0Var2 != null && (file = wp0Var2.d) != null && file.exists()) {
                                    File file2 = wp0Var2.d;
                                    gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    f31Var2.d = getBulletin();
                }
                setButton(f31Var2);
            }
        }
    }

    public final boolean g(wp0 wp0Var) {
        wp0 wp0Var2 = this.f;
        up0 up0Var = this.c;
        if (wp0Var2 != wp0Var) {
            lm lmVar = up0Var.k;
            up0Var.h = false;
            lmVar.getClass();
            lmVar.e(true, 0.0f);
            t69 t69Var = up0Var.l;
            if (t69Var != null) {
                t69Var.x(true);
                up0Var.l = null;
            }
            lm lmVar2 = up0Var.i;
            up0Var.f = false;
            lmVar2.getClass();
            lmVar2.e(true, 0.0f);
        }
        this.f = wp0Var;
        this.d.setText(wp0Var.c);
        boolean c = wp0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = wp0Var.b();
            up0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            up0Var.f = z;
            if (z) {
                up0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            up0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(ue6.M0(2131753056, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(gl.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(gl.j0(((Long) obj).longValue(), false, false) + " / " + gl.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (wp0Var.i) {
            h31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (wp0Var.h) {
            textView.setText(ue6.M0(2131753057, null));
            setButton(2);
            if (!up0Var.h) {
                up0Var.h = true;
                t69 t69Var2 = new t69(R.raw.contact_check, gl.M(40.0f), gl.M(40.0f));
                up0Var.l = t69Var2;
                t69Var2.M(up0Var.a);
                up0Var.l.E(true);
                up0Var.l.start();
                up0Var.g = 1.0f;
            }
            h31 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // c21, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        tp0 tp0Var = this.b;
        tp0Var.getClass();
        boolean z = i >= 0;
        tp0Var.e = z;
        if (z) {
            tp0Var.f = i;
        }
        tp0Var.invalidateSelf();
    }

    @Override // l21, xsb
    public final void updateColors() {
        super.updateColors();
        tp0 tp0Var = this.b;
        if (tp0Var != null) {
            try {
                tp0Var.a.setColor(etb.v0(etb.wj, this.a));
                tp0Var.invalidateSelf();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
