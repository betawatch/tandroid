// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xp4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public xp4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // to9
    public final int b() {
        return this.e.n.size();
    }

    @Override // to9
    public final int d(int i) {
        vp4 vp4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (vp4Var = (vp4) arrayList.get(i)) == null) {
            return 3;
        }
        return vp4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c9  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        vp4 vp4Var = (vp4) arrayList.get(i);
        if (vp4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((vp4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = pp9Var.f;
            View view = pp9Var.a;
            if (i3 == 0) {
                ((or5) view).setText(vp4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    xod xodVar = (xod) view;
                    if (TextUtils.isEmpty(vp4Var.c)) {
                        xodVar.setText(null);
                        xodVar.setFixedSize(12);
                    } else {
                        xodVar.setFixedSize(0);
                        xodVar.setText(vp4Var.c);
                    }
                    xodVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        lod lodVar = (lod) view;
                        lodVar.f(vp4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        lodVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    yp4 yp4Var = (yp4) view;
                    n2c n2cVar = vp4Var.e;
                    yp4Var.d = z2;
                    yp4Var.e = n2cVar;
                    yp4Var.setWillNotDraw(!z2);
                    yp4Var.a.setText(n2cVar.filter.title.text);
                    yp4Var.b.setText(n2cVar.description);
                    return;
                }
                zp4 zp4Var = (zp4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = ord.v0(null, ord.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.e7, false), mode));
                kr2 kr2Var = new kr2(drawable, drawable2);
                zp4Var.a.l(((Object) vp4Var.c) + "", false);
                zp4Var.b.setImageDrawable(kr2Var);
                return;
            }
            tp4 tp4Var = (tp4) view;
            qp7 qp7Var = vp4Var.d;
            ImageView imageView = tp4Var.c;
            i5b i5bVar = tp4Var.a;
            View view2 = tp4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = tp4Var.L;
            qp7 qp7Var2 = tp4Var.y;
            int i4 = qp7Var2 == null ? -1 : qp7Var2.a;
            tp4Var.y = qp7Var;
            int i5 = qp7Var == null ? -1 : qp7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? qp7Var.m : -1;
            if (i6 >= 0 && qp7Var.m != tp4Var.e) {
                int M = an.M(22.0f);
                int[] iArr = ord.l8;
                tp4Var.e = i6;
                ShapeDrawable I = ord.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                tp4Var.e = i6;
                qsd.B(view2, I, qsd.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != tp4Var.d) {
                ValueAnimator valueAnimator = tp4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (i4 == i5) {
                    float alpha = imageView.getAlpha();
                    float f = i6 >= 0 ? 0.0f : 1.0f;
                    float[] fArr = new float[2];
                    fArr[0] = alpha;
                    fArr[c] = f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    tp4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new gh4(tp4Var, b));
                    tp4Var.H.setInterpolator(d93.h);
                    tp4Var.H.setDuration(340L);
                    tp4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    tp4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                tp4Var.d = i6;
            }
            tp4Var.n.setVisibility(qp7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!qp7Var.d()) {
                int i7 = qp7Var.g;
                int i8 = kq7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.M0(2131750714, null));
                    }
                    if ((qp7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.M0(2131750641, null));
                    }
                    if ((qp7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.M0(2131750697, null));
                    }
                    if ((qp7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.M0(2131750723, null));
                    }
                    if ((qp7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.M0(2131750724, null));
                    }
                    if (qp7Var.h.isEmpty() || !qp7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.G(qp7Var.i.size() + qp7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(qo6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = qp7Var.b;
                    if (qp7Var.d()) {
                        str2 = qo6.M0(2131750730, str);
                    }
                    if (!z) {
                        tp4Var.x = tp4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable O5 = vh7.O5(w50.f(i5bVar, str2, false, null, 0), qp7Var.c, i5bVar.getPaint().getFontMetricsInt(), false);
                    i5bVar.setEmojiCacheType(!qp7Var.n ? 26 : 0);
                    i5bVar.l(O5, false);
                    tp4Var.b.setText(sb);
                    tp4Var.w = z2;
                    d = qp7Var.d();
                    ImageView imageView2 = tp4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    tp4Var.invalidate();
                }
            }
            sb.append(qo6.M0(2131750730, null));
            if (qp7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(qo6.G(qp7Var.i.size() + qp7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = qp7Var.b;
            if (qp7Var.d()) {
            }
            if (!z) {
            }
            Spannable O52 = vh7.O5(w50.f(i5bVar, str22, false, null, 0), qp7Var.c, i5bVar.getPaint().getFontMetricsInt(), false);
            i5bVar.setEmojiCacheType(!qp7Var.n ? 26 : 0);
            i5bVar.l(O52, false);
            tp4Var.b.setText(sb);
            tp4Var.w = z2;
            d = qp7Var.d();
            ImageView imageView22 = tp4Var.h;
            if (d) {
            }
            tp4Var.invalidate();
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new or5(context);
        } else if (i != 1) {
            if (i == 2) {
                tp4 tp4Var = new tp4(this.e, context);
                tp4Var.setOnReorderButtonTouchListener(new h8(this, tp4Var, r8));
                tp4Var.setOnOptionsClick(new pk3(this, (byte) 20));
                frameLayout = tp4Var;
            } else if (i == 3) {
                frameLayout = new xod(context);
            } else if (i == 4) {
                zp4 zp4Var = new zp4(context);
                i5b i5bVar = new i5b(context);
                zp4Var.a = i5bVar;
                i5bVar.setTextSize(16);
                i5bVar.setGravity(qo6.a0 ? (byte) 5 : (byte) 3);
                int i2 = ord.i6;
                qsd.W(i5bVar, i2, null);
                i5bVar.setTag(Integer.valueOf(i2));
                zp4Var.addView(i5bVar);
                ImageView imageView = new ImageView(context);
                zp4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                zp4Var.addView(imageView);
                frameLayout = zp4Var;
            } else if (i != 6) {
                yp4 yp4Var = new yp4(context);
                TextView textView = new TextView(context);
                yp4Var.a = textView;
                qsd.X(textView, ord.A6, null);
                g19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(qo6.a0 ? 5 : 3);
                yp4Var.addView(textView, tzg.d(-2, -2.0f, qo6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                yp4Var.b = textView2;
                qsd.X(textView2, ord.t6, null);
                g19.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(qo6.a0 ? 5 : 3);
                yp4Var.addView(textView2, tzg.d(-2, -2.0f, qo6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                id9 id9Var = new id9(context);
                yp4Var.c = id9Var;
                id9Var.setText(qo6.M0(2131754479, null));
                qsd.X(id9Var, ord.Bi, null);
                id9Var.setProgressColor(ord.v0(null, ord.wi, false));
                int i3 = ord.xi;
                int v0 = ord.v0(null, i3, false);
                ord.v0(null, ord.zi, false);
                id9Var.setBackground(grd.e(v0, 14.0f));
                Drawable background = id9Var.getBackground();
                msd M = qsd.M(i3);
                id9Var.setBackground(background);
                qsd.j(id9Var, background, M, null, null);
                yp4Var.addView(id9Var, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                yp4Var.setAddOnClickListener(new qk3(this, yp4Var, (byte) 13));
                frameLayout = yp4Var;
            } else {
                frameLayout = new lod(context);
            }
        } else {
            SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, 2131751638, new Object[0]));
            up4 up4Var = new up4(context);
            tj9 tj9Var = new tj9(context);
            up4Var.a = tj9Var;
            tj9Var.f(R.raw.filters, 90, 90, null);
            tj9Var.setScaleType(ImageView.ScaleType.CENTER);
            tj9Var.d();
            tj9Var.setImportantForAccessibility(2);
            up4Var.addView(tj9Var, tzg.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            tj9Var.setOnClickListener(new pk3(up4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            qsd.X(textView3, ord.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(X2);
            up4Var.addView(textView3, tzg.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = up4Var;
        }
        return new yn9(frameLayout);
    }
}
