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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zo4 extends oa {
    public final Context d;
    public final /* synthetic */ FiltersSetupActivity e;

    public zo4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return (i == 3 || i == 0 || i == 5 || i == 1) ? false : true;
    }

    @Override // gn9
    public final int b() {
        return this.e.n.size();
    }

    @Override // gn9
    public final int d(int i) {
        xo4 xo4Var;
        ArrayList arrayList = this.e.n;
        if (i < 0 || i >= arrayList.size() || (xo4Var = (xo4) arrayList.get(i)) == null) {
            return 3;
        }
        return xo4Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c3  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        char c;
        boolean z;
        String str;
        boolean d;
        FiltersSetupActivity filtersSetupActivity = this.e;
        ArrayList arrayList = filtersSetupActivity.n;
        xo4 xo4Var = (xo4) arrayList.get(i);
        if (xo4Var != null) {
            int i2 = i + 1;
            boolean z2 = i2 < arrayList.size() && ((xo4) arrayList.get(i2)).a != 3;
            boolean z3 = i2 >= arrayList.size();
            int i3 = co9Var.f;
            View view = co9Var.a;
            if (i3 == 0) {
                ((qq5) view).setText(xo4Var.c);
                return;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    r3c r3cVar = (r3c) view;
                    if (TextUtils.isEmpty(xo4Var.c)) {
                        r3cVar.setText(null);
                        r3cVar.setFixedSize(12);
                    } else {
                        r3cVar.setFixedSize(0);
                        r3cVar.setText(xo4Var.c);
                    }
                    r3cVar.setBottomPadding(z3 ? 32 : 17);
                    return;
                }
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return;
                        }
                        f3c f3cVar = (f3c) view;
                        f3cVar.f(xo4Var.c, filtersSetupActivity.getMessagesController().r4, z2);
                        f3cVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        return;
                    }
                    ap4 ap4Var = (ap4) view;
                    TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = xo4Var.e;
                    ap4Var.d = z2;
                    ap4Var.e = tL_dialogFilterSuggested;
                    ap4Var.setWillNotDraw(!z2);
                    ap4Var.a.setText(tL_dialogFilterSuggested.filter.title.text);
                    ap4Var.b.setText(tL_dialogFilterSuggested.description);
                    return;
                }
                bp4 bp4Var = (bp4) view;
                Context context = this.d;
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int v0 = j6c.v0(null, j6c.H6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                drawable2.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.e7, false), mode));
                pq2 pq2Var = new pq2(drawable, drawable2);
                bp4Var.a.l(((Object) xo4Var.c) + "", false);
                bp4Var.b.setImageDrawable(pq2Var);
                return;
            }
            vo4 vo4Var = (vo4) view;
            ko7 ko7Var = xo4Var.d;
            ImageView imageView = vo4Var.c;
            t3b t3bVar = vo4Var.a;
            View view2 = vo4Var.f;
            FiltersSetupActivity filtersSetupActivity2 = vo4Var.L;
            ko7 ko7Var2 = vo4Var.y;
            int i4 = ko7Var2 == null ? -1 : ko7Var2.a;
            vo4Var.y = ko7Var;
            int i5 = ko7Var == null ? -1 : ko7Var.a;
            if (i4 != i5) {
                z = true;
                c = 1;
            } else {
                c = 1;
                z = false;
            }
            int i6 = filtersSetupActivity2.getMessagesController().r4 ? ko7Var.m : -1;
            if (i6 >= 0 && ko7Var.m != vo4Var.e) {
                int M = cm.M(22.0f);
                int[] iArr = j6c.l8;
                vo4Var.e = i6;
                ShapeDrawable H = j6c.H(M, filtersSetupActivity2.getThemedColor(iArr[i6 % iArr.length]));
                vo4Var.e = i6;
                m7c.B(view2, H, m7c.M(iArr[i6 % iArr.length]), filtersSetupActivity2.getResourceProvider());
            }
            if (i6 != vo4Var.d) {
                ValueAnimator valueAnimator = vo4Var.H;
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
                    vo4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new kg4((Object) vo4Var, (byte) 7));
                    vo4Var.H.setInterpolator(i83.h);
                    vo4Var.H.setDuration(340L);
                    vo4Var.H.setStartDelay((i6 >= 0 ? Math.max(0, filtersSetupActivity2.w - i) : Math.max(0, i - filtersSetupActivity2.s)) * 27);
                    vo4Var.H.start();
                } else {
                    imageView.setScaleX(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setScaleY(i6 >= 0 ? 0.5f : 1.0f);
                    imageView.setAlpha(i6 >= 0 ? 0.0f : 1.0f);
                    view2.setScaleX(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setScaleY(i6 >= 0 ? 1.0f : 0.5f);
                    view2.setAlpha(i6 >= 0 ? 1.0f : 0.0f);
                }
                vo4Var.d = i6;
            }
            vo4Var.n.setVisibility(ko7Var.c() ? 0 : 8);
            StringBuilder sb = new StringBuilder();
            if (!ko7Var.d()) {
                int i7 = ko7Var.g;
                int i8 = ep7.A5;
                if ((i7 & i8) != i8) {
                    if ((i7 & 1) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.M0(2131750750, null));
                    }
                    if ((ko7Var.g & 2) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.M0(2131750677, null));
                    }
                    if ((ko7Var.g & 4) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.M0(2131750733, null));
                    }
                    if ((ko7Var.g & 8) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.M0(2131750759, null));
                    }
                    if ((ko7Var.g & 16) != 0) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.M0(2131750760, null));
                    }
                    if (ko7Var.h.isEmpty() || !ko7Var.i.isEmpty()) {
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.G(ko7Var.i.size() + ko7Var.h.size(), "Exception", new Object[0]));
                    }
                    if (sb.length() != 0) {
                        str = null;
                        sb.append(on6.M0(2131750685, null));
                    } else {
                        str = null;
                    }
                    String str2 = ko7Var.b;
                    if (ko7Var.d()) {
                        str2 = on6.M0(2131750766, str);
                    }
                    if (!z) {
                        vo4Var.x = vo4Var.y.p ? 1.0f : 0.0f;
                    }
                    Spannable H5 = ug7.H5(y40.f(t3bVar, str2, false, null, 0), ko7Var.c, t3bVar.getPaint().getFontMetricsInt(), false);
                    t3bVar.setEmojiCacheType(!ko7Var.n ? 26 : 0);
                    t3bVar.l(H5, false);
                    vo4Var.b.setText(sb);
                    vo4Var.w = z2;
                    d = ko7Var.d();
                    ImageView imageView2 = vo4Var.h;
                    if (d) {
                        imageView2.setVisibility(0);
                    } else {
                        imageView2.setVisibility(8);
                    }
                    vo4Var.invalidate();
                }
            }
            sb.append(on6.M0(2131750766, null));
            if (ko7Var.h.isEmpty()) {
            }
            if (sb.length() != 0) {
            }
            sb.append(on6.G(ko7Var.i.size() + ko7Var.h.size(), "Exception", new Object[0]));
            if (sb.length() != 0) {
            }
            String str22 = ko7Var.b;
            if (ko7Var.d()) {
            }
            if (!z) {
            }
            Spannable H52 = ug7.H5(y40.f(t3bVar, str22, false, null, 0), ko7Var.c, t3bVar.getPaint().getFontMetricsInt(), false);
            t3bVar.setEmojiCacheType(!ko7Var.n ? 26 : 0);
            t3bVar.l(H52, false);
            vo4Var.b.setText(sb);
            vo4Var.w = z2;
            d = ko7Var.d();
            ImageView imageView22 = vo4Var.h;
            if (d) {
            }
            vo4Var.invalidate();
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.d;
        if (i == 0) {
            frameLayout = new qq5(context);
        } else if (i != 1) {
            if (i == 2) {
                vo4 vo4Var = new vo4(this.e, context);
                vo4Var.setOnReorderButtonTouchListener(new h8(this, vo4Var, r8));
                vo4Var.setOnOptionsClick(new kk3(this, (byte) 19));
                frameLayout = vo4Var;
            } else if (i == 3) {
                frameLayout = new r3c(context);
            } else if (i == 4) {
                bp4 bp4Var = new bp4(context);
                t3b t3bVar = new t3b(context);
                bp4Var.a = t3bVar;
                t3bVar.setTextSize(16);
                t3bVar.setGravity(on6.a0 ? (byte) 5 : (byte) 3);
                int i2 = j6c.i6;
                m7c.W(t3bVar, i2, null);
                t3bVar.setTag(Integer.valueOf(i2));
                bp4Var.addView(t3bVar);
                ImageView imageView = new ImageView(context);
                bp4Var.b = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                bp4Var.addView(imageView);
                frameLayout = bp4Var;
            } else if (i != 6) {
                ap4 ap4Var = new ap4(context);
                TextView textView = new TextView(context);
                ap4Var.a = textView;
                m7c.X(textView, j6c.A6, null);
                wz8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setGravity(on6.a0 ? 5 : 3);
                ap4Var.addView(textView, zdf.d(-2, -2.0f, on6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                TextView textView2 = new TextView(context);
                ap4Var.b = textView2;
                m7c.X(textView2, j6c.t6, null);
                wz8.x(textView2, 1, 13.0f, 1, 1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(truncateAt);
                textView2.setGravity(on6.a0 ? 5 : 3);
                ap4Var.addView(textView2, zdf.d(-2, -2.0f, on6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                ub9 ub9Var = new ub9(context);
                ap4Var.c = ub9Var;
                ub9Var.setText(on6.M0(2131754479, null));
                m7c.X(ub9Var, j6c.Bi, null);
                ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
                int i3 = j6c.xi;
                int v0 = j6c.v0(null, i3, false);
                j6c.v0(null, j6c.zi, false);
                ub9Var.setBackground(b6c.e(v0, 14.0f));
                Drawable background = ub9Var.getBackground();
                i7c M = m7c.M(i3);
                ub9Var.setBackground(background);
                m7c.j(ub9Var, background, M, null, null);
                ap4Var.addView(ub9Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                ap4Var.setAddOnClickListener(new tj3(this, ap4Var, (byte) 13));
                frameLayout = ap4Var;
            } else {
                frameLayout = new f3c(context);
            }
        } else {
            SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, 2131751674, new Object[0]));
            wo4 wo4Var = new wo4(context);
            ei9 ei9Var = new ei9(context);
            wo4Var.a = ei9Var;
            ei9Var.f(R.raw.filters, 90, 90, null);
            ei9Var.setScaleType(ImageView.ScaleType.CENTER);
            ei9Var.d();
            ei9Var.setImportantForAccessibility(2);
            wo4Var.addView(ei9Var, zdf.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
            ei9Var.setOnClickListener(new kk3(wo4Var, (byte) 18));
            TextView textView3 = new TextView(context);
            m7c.X(textView3, j6c.v6, null);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(V2);
            wo4Var.addView(textView3, zdf.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
            frameLayout = wo4Var;
        }
        return new lm9(frameLayout);
    }
}
