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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wp4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public wp4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // un9
    public final int b() {
        return this.e.n.size();
    }

    @Override // un9
    public final int d(int i) {
        up4 up4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (up4Var = (up4) arrayList.get(i)) == null) {
            return 3;
        }
        return up4Var.a;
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        up4 up4Var = (up4) arrayList.get(i);
        if (up4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((up4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = qo9Var.f;
            View view = qo9Var.a;
            if (i3 == 0) {
                ((mr5) view).setText(up4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    ond ondVar = (ond) view;
                    if (TextUtils.isEmpty(up4Var.c)) {
                        ondVar.setText(null);
                        ondVar.setFixedSize(12);
                    } else {
                        ondVar.setFixedSize(0);
                        ondVar.setText(up4Var.c);
                    }
                    ondVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        cnd cndVar = (cnd) view;
                        cndVar.f(up4Var.c, filtersSetupActivity.getMessagesController().s4, z2);
                        cndVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    xp4 xp4Var = (xp4) view;
                    g1c g1cVar = up4Var.e;
                    xp4Var.d = z2;
                    xp4Var.e = g1cVar;
                    xp4Var.setWillNotDraw(!z2);
                    xp4Var.a.setText(g1cVar.filter.title.text);
                    xp4Var.b.setText(g1cVar.description);
                    return;
                }
                yp4 yp4Var = (yp4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = fqd.v0(null, fqd.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.e7, false), mode));
                jr2 jr2Var = new jr2(drawable, drawable2);
                yp4Var.a.l(((Object) up4Var.c) + "", false);
                yp4Var.b.setImageDrawable(jr2Var);
                return;
            }
            sp4 sp4Var = (sp4) view;
            cp7 cp7Var = up4Var.d;
            ImageView imageView = sp4Var.c;
            j4b j4bVar = sp4Var.a;
            View view2 = sp4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = sp4Var.L;
            cp7 cp7Var2 = sp4Var.y;
            int i4 = cp7Var2 == null ? -1 : cp7Var2.a;
            sp4Var.y = cp7Var;
            int i5 = cp7Var == null ? -1 : cp7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().s4 ? cp7Var.m : -1;
            if (i6 >= 0 && cp7Var.m != sp4Var.e) {
                int M = an.M(22.0f);
                int[] iArr = fqd.l8;
                sp4Var.e = i6;
                ShapeDrawable I = fqd.I(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                sp4Var.e = i6;
                hrd.B(view2, I, hrd.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            byte b = 8;
            if (i6 != sp4Var.d) {
                ValueAnimator valueAnimator = sp4Var.H;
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
                    sp4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new fh4(sp4Var, b));
                    sp4Var.H.setInterpolator(c93.h);
                    sp4Var.H.setDuration(340L);
                    sp4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    sp4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                sp4Var.d = i6;
            }
            sp4Var.n.setVisibility(cp7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!cp7Var.d()) {
                int i7 = cp7Var.g;
                int i8 = wp7.B5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.M0(2131750714, null));
                    }
                    if ((cp7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.M0(2131750641, null));
                    }
                    if ((cp7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.M0(2131750697, null));
                    }
                    if ((cp7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.M0(2131750723, null));
                    }
                    if ((cp7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.M0(2131750724, null));
                    }
                    if (cp7Var.h.isEmpty() || !cp7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.G(cp7Var.i.size() + cp7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(oo6.M0(2131750649, null));
                    } else {
                        str = null;
                    }
                    String str2 = cp7Var.b;
                    if (cp7Var.d()) {
                        str2 = oo6.M0(2131750730, str);
                    }
                    if (!z) {
                        sp4Var.x = sp4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable O5 = hh7.O5(w50.f(j4bVar, str2, false, null, 0), cp7Var.c, j4bVar.getPaint().getFontMetricsInt(), false);
                    j4bVar.setEmojiCacheType(!cp7Var.n ? 26 : 0);
                    j4bVar.l(O5, false);
                    sp4Var.b.setText(sb);
                    sp4Var.w = z2;
                    d = cp7Var.d();
                    ImageView imageView2 = sp4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    sp4Var.invalidate();
                }
            }
            sb.append(oo6.M0(2131750730, null));
            if (cp7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(oo6.G(cp7Var.i.size() + cp7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = cp7Var.b;
            if (cp7Var.d()) {
            }
            if (!z) {
            }
            Spannable O52 = hh7.O5(w50.f(j4bVar, str22, false, null, 0), cp7Var.c, j4bVar.getPaint().getFontMetricsInt(), false);
            j4bVar.setEmojiCacheType(!cp7Var.n ? 26 : 0);
            j4bVar.l(O52, false);
            sp4Var.b.setText(sb);
            sp4Var.w = z2;
            d = cp7Var.d();
            ImageView imageView22 = sp4Var.h;
            if (d) {
            }
            sp4Var.invalidate();
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new mr5(context);
        } else if (i != 1) {
            if (i == 2) {
                sp4 sp4Var = new sp4(this.e, context);
                sp4Var.setOnReorderButtonTouchListener(new h8(this, sp4Var, r8));
                sp4Var.setOnOptionsClick(new ok3(this, (byte) 20));
                frameLayout = sp4Var;
            } else if (i == 3) {
                frameLayout = new ond(context);
            } else if (i == 4) {
                yp4 yp4Var = new yp4(context);
                j4b j4bVar = new j4b(context);
                yp4Var.a = j4bVar;
                j4bVar.setTextSize(16);
                j4bVar.setGravity(oo6.a0 ? (byte) 5 : (byte) 3);
                int i2 = fqd.i6;
                hrd.W(j4bVar, i2, null);
                j4bVar.setTag(Integer.valueOf(i2));
                yp4Var.addView(j4bVar);
                ImageView imageView = new ImageView(context);
                yp4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                yp4Var.addView(imageView);
                frameLayout = yp4Var;
            } else if (i != 6) {
                xp4 xp4Var = new xp4(context);
                TextView textView = new TextView(context);
                xp4Var.a = textView;
                hrd.X(textView, fqd.A6, null);
                g09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(oo6.a0 ? 5 : 3);
                xp4Var.addView(textView, hyg.d(-2, -2.0f, oo6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                xp4Var.b = textView2;
                hrd.X(textView2, fqd.t6, null);
                g09.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(oo6.a0 ? 5 : 3);
                xp4Var.addView(textView2, hyg.d(-2, -2.0f, oo6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                ic9 ic9Var = new ic9(context);
                xp4Var.c = ic9Var;
                ic9Var.setText(oo6.M0(2131754479, null));
                hrd.X(ic9Var, fqd.Bi, null);
                ic9Var.setProgressColor(fqd.v0(null, fqd.wi, false));
                int i3 = fqd.xi;
                int v0 = fqd.v0(null, i3, false);
                fqd.v0(null, fqd.zi, false);
                ic9Var.setBackground(xpd.e(v0, 14.0f));
                Drawable background = ic9Var.getBackground();
                drd M = hrd.M(i3);
                ic9Var.setBackground(background);
                hrd.j(ic9Var, background, M, null, null);
                xp4Var.addView(ic9Var, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                xp4Var.setAddOnClickListener(new pk3(this, xp4Var, (byte) 13));
                frameLayout = xp4Var;
            } else {
                frameLayout = new cnd(context);
            }
        } else {
            SpannableStringBuilder X2 = an.X2(oo6.a0(null, null, 2131751638, new Object[0]));
            tp4 tp4Var = new tp4(context);
            ti9 ti9Var = new ti9(context);
            tp4Var.a = ti9Var;
            ti9Var.f(R.raw.filters, 90, 90, null);
            ti9Var.setScaleType(ImageView.ScaleType.CENTER);
            ti9Var.d();
            ti9Var.setImportantForAccessibility(2);
            tp4Var.addView(ti9Var, hyg.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            ti9Var.setOnClickListener(new ok3(tp4Var, (byte) 19));
            TextView textView3 = new TextView(context);
            hrd.X(textView3, fqd.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(X2);
            tp4Var.addView(textView3, hyg.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = tp4Var;
        }
        return new zm9(frameLayout);
    }
}
