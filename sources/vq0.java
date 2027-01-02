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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class vq0 extends t21 {
    public final ave a;
    public final tq0 b;
    public final uq0 c;
    public final TextView d;
    public final TextView e;
    public wq0 f;
    public int h;

    public vq0(Context context, ave aveVar) {
        super(context, aveVar);
        this.h = 0;
        this.a = aveVar;
        tq0 tq0Var = new tq0(pm.M(10.0f));
        tq0Var.a.setColor(eve.u0(eve.oj, aveVar));
        this.b = tq0Var;
        setBackground(tq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uq0 uq0Var = new uq0(context, imageView);
        this.c = uq0Var;
        imageView.setImageDrawable(uq0Var);
        addView(imageView, f2i.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = eve.qj;
        fwe.X(textView, i, aveVar);
        textView.setTypeface(pm.o());
        TextView i2 = dja.i(linearLayout, textView, f2i.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = i2;
        i2.setTextSize(1, 13.0f);
        fwe.X(i2, i, aveVar);
        linearLayout.addView(i2, f2i.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((s21) null);
                return;
            }
            ave aveVar = this.a;
            final byte b = 1;
            if (i == 1) {
                u31 u31Var = new u31(aveVar, getContext(), true);
                u31Var.e(md6.M0(2131753029, null));
                final byte b2 = 0;
                u31Var.b = new Runnable(this) { // from class: sq0
                    public final /* synthetic */ vq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b2;
                        vq0 vq0Var = this.b;
                        switch (b3) {
                            case 0:
                                w31 bulletin = vq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                wq0 wq0Var = vq0Var.f;
                                if (wq0Var != null) {
                                    wq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                w31 bulletin2 = vq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                wq0 wq0Var2 = vq0Var.f;
                                if (wq0Var2 != null && (file = wq0Var2.d) != null && file.exists()) {
                                    File file2 = wq0Var2.d;
                                    pm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u31Var.d = getBulletin();
                }
                setButton(u31Var);
                return;
            }
            if (i == 2) {
                u31 u31Var2 = new u31(aveVar, getContext(), true);
                u31Var2.e(md6.M0(2131753028, null));
                u31Var2.b = new Runnable(this) { // from class: sq0
                    public final /* synthetic */ vq0 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        File file;
                        byte b3 = b;
                        vq0 vq0Var = this.b;
                        switch (b3) {
                            case 0:
                                w31 bulletin = vq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                wq0 wq0Var = vq0Var.f;
                                if (wq0Var != null) {
                                    wq0Var.a();
                                    break;
                                }
                                break;
                            default:
                                w31 bulletin2 = vq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                wq0 wq0Var2 = vq0Var.f;
                                if (wq0Var2 != null && (file = wq0Var2.d) != null && file.exists()) {
                                    File file2 = wq0Var2.d;
                                    pm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (getBulletin() != null) {
                    u31Var2.d = getBulletin();
                }
                setButton(u31Var2);
            }
        }
    }

    public final boolean g(wq0 wq0Var) {
        wq0 wq0Var2 = this.f;
        uq0 uq0Var = this.c;
        if (wq0Var2 != wq0Var) {
            un unVar = uq0Var.k;
            uq0Var.h = false;
            unVar.getClass();
            unVar.f(true, 0.0f);
            n39 n39Var = uq0Var.l;
            if (n39Var != null) {
                n39Var.y(true);
                uq0Var.l = null;
            }
            un unVar2 = uq0Var.i;
            uq0Var.f = false;
            unVar2.getClass();
            unVar2.f(true, 0.0f);
        }
        this.f = wq0Var;
        this.d.setText(wq0Var.c);
        boolean c = wq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = wq0Var.b();
            uq0Var.getClass();
            boolean z = ((Long) b.second).longValue() > 0;
            uq0Var.f = z;
            if (z) {
                uq0Var.g = Utilities.i(((Long) b.first).longValue() / ((Long) b.second).longValue(), 1.0f, 0.0f);
            }
            uq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(md6.M0(2131753026, null));
            } else {
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue <= 0) {
                    textView.setText(pm.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(pm.j0(((Long) obj).longValue(), false, false) + " / " + pm.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        }
        if (wq0Var.i) {
            w31 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        }
        if (wq0Var.h) {
            textView.setText(md6.M0(2131753027, null));
            setButton(2);
            if (!uq0Var.h) {
                uq0Var.h = true;
                n39 n39Var2 = new n39(R.raw.contact_check, pm.M(40.0f), pm.M(40.0f));
                uq0Var.l = n39Var2;
                n39Var2.N(uq0Var.a);
                uq0Var.l.F(true);
                uq0Var.l.start();
                uq0Var.g = 1.0f;
            }
            w31 bulletin2 = getBulletin();
            if (bulletin2 != null) {
                bulletin2.i(false);
                bulletin2.j = 5000;
                bulletin2.i(true);
            }
        }
        return false;
    }

    @Override // t21, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(68.0f), TLObject.FLAG_30));
    }

    public void setArrow(int i) {
        tq0 tq0Var = this.b;
        tq0Var.getClass();
        boolean z = i >= 0;
        tq0Var.e = z;
        if (z) {
            tq0Var.f = i;
        }
        tq0Var.invalidateSelf();
    }

    @Override // c31, xue
    public final void updateColors() {
        super.updateColors();
        tq0 tq0Var = this.b;
        if (tq0Var != null) {
            try {
                tq0Var.a.setColor(eve.u0(eve.oj, this.a));
                tq0Var.invalidateSelf();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
