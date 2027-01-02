// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z71 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ z71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = z89Var.b();
                b81 b81Var = (b81) this.f;
                if (b == b81Var.N || (((i = z89Var.f) == 2 && b81Var.K > 0 && !b81Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            case 1:
                int i2 = z89Var.f;
                if (i2 != 3 && i2 != 0 && i2 != 2 && i2 != 5 && i2 != 9 && i2 != 11) {
                    break;
                }
                break;
            case 2:
                int i3 = z89Var.f;
                if (i3 != 3 && i3 != 0 && i3 != 5 && i3 != 1) {
                    break;
                }
                break;
            default:
                int i4 = z89Var.f;
                if (i4 != 0 && i4 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // d89
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((b81) eVar).j0.size();
            case 1:
                return ((fg4) eVar).T.size();
            case 2:
                return ((FiltersSetupActivity) eVar).n.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // d89
    public final int d(int i) {
        wh4 wh4Var;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((w71) ((b81) eVar).j0.get(i)).a;
            case 1:
                ag4 ag4Var = (ag4) ((fg4) eVar).T.get(i);
                if (ag4Var != null) {
                    return ag4Var.a;
                }
                return 3;
            case 2:
                ArrayList arrayList = ((FiltersSetupActivity) eVar).n;
                if (i < 0 || i >= arrayList.size() || (wh4Var = (wh4) arrayList.get(i)) == null) {
                    return 3;
                }
                return wh4Var.a;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList2.size()) {
                    return 5;
                }
                return ((qs7) arrayList2.get(i)).a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03e7  */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        int i2;
        long j;
        ?? r9;
        String format;
        String M0;
        CharSequence charSequence;
        String M02;
        int i3;
        int i4;
        String str;
        boolean d;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                b81 b81Var = (b81) eVar;
                ArrayList arrayList = b81Var.j0;
                w71 w71Var = (w71) arrayList.get(i);
                int i5 = z89Var.f;
                View view = z89Var.a;
                if (i5 == 0) {
                    tte tteVar = (tte) view;
                    if (i == b81Var.N) {
                        tteVar.c(md6.M0(2131748035, null), null, false, false);
                        break;
                    }
                } else if (i5 == 1) {
                    ((mse) view).setText(pm.X2(w71Var.e));
                    break;
                } else if (i5 == 2) {
                    final q2b q2bVar = (q2b) view;
                    boolean z = b81Var.O;
                    long j2 = b81Var.e;
                    long j3 = b81Var.K;
                    long j4 = b81Var.M;
                    long j5 = b81Var.L;
                    mi4 mi4Var = q2bVar.M;
                    View view2 = q2bVar.x;
                    TextView textView = q2bVar.n;
                    TextView textView2 = q2bVar.h;
                    TextView textView3 = q2bVar.w;
                    tte tteVar2 = q2bVar.H;
                    q2bVar.e = z;
                    TextView textView4 = q2bVar.r;
                    textView4.setText(md6.a0("TotalDeviceFreeSize", null, 2131743324, pm.j0(j4, false, false)));
                    TextView textView5 = q2bVar.s;
                    long j6 = j5 - j4;
                    textView5.setText(md6.a0("TotalDeviceSize", null, 2131743323, pm.j0(j6, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        tteVar2.setVisibility(8);
                        q2bVar.I = 0.0f;
                        q2bVar.J = 0.0f;
                        if (mi4Var != null) {
                            mi4Var.c(textView3);
                        }
                    } else {
                        if (mi4Var != null) {
                            mi4Var.h0(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j3 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            tteVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            tteVar2.c(md6.M0(2131751970, null), pm.j0(j3, false, false), false, true);
                            textView2.setText(md6.a0("TelegramCacheSize", null, 2131743597, pm.j0(j3 + j2, false, false)));
                            j = j2;
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            j = j2;
                            textView.setText(md6.a0("LocalDatabaseSize", null, 2131748405, pm.j0(j, false, false)));
                            view2.setVisibility(8);
                            tteVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j5;
                        float f2 = (j3 + j) / f;
                        float f3 = j6 / f;
                        if (q2bVar.I != f2) {
                            ValueAnimator valueAnimator = q2bVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(q2bVar.I, f2);
                            q2bVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p2b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    q2b q2bVar2 = q2bVar;
                                    q2bVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            q2bVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            q2bVar2.invalidate();
                                            break;
                                        default:
                                            q2bVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            q2bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            q2bVar.K.start();
                        }
                        if (q2bVar.J != f3) {
                            ValueAnimator valueAnimator2 = q2bVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(q2bVar.J, f3);
                            q2bVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p2b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    q2b q2bVar2 = q2bVar;
                                    q2bVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            q2bVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            q2bVar2.invalidate();
                                            break;
                                        default:
                                            q2bVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            q2bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            q2bVar.L.start();
                        }
                    }
                    fwe.X(tteVar2.getTextView(), eve.A6, null);
                    q2bVar.requestLayout();
                    break;
                } else if (i5 == 3) {
                    bh5 bh5Var = (bh5) view;
                    bh5Var.setText(((w71) arrayList.get(i)).d);
                    ((w71) arrayList.get(i)).getClass();
                    bh5Var.setTopMargin(15);
                    ((w71) arrayList.get(i)).getClass();
                    bh5Var.setBottomMargin(0);
                    break;
                } else if (i5 == 7) {
                    wre wreVar = (wre) view;
                    y61 y61Var = b81Var.getMessagesController().n4;
                    int i6 = w71Var.c;
                    int size = y61Var.d(((w71) arrayList.get(i)).c).size();
                    CharSequence G = size > 0 ? md6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f4 = y61.f(y61Var.c(i6));
                    if (((w71) arrayList.get(i)).c == 0) {
                        wreVar.r(md6.M0(2131746286, null), f4, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else if (((w71) arrayList.get(i)).c == 1) {
                        wreVar.r(md6.M0(2131749099, null), f4, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                    } else if (((w71) arrayList.get(i)).c == 2) {
                        wreVar.r(md6.M0(2131752593, null), f4, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                    } else if (((w71) arrayList.get(i)).c == 3) {
                        wreVar.r(md6.M0(2131752589, null), f4, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                    }
                    wreVar.setSubtitle(G);
                    break;
                } else {
                    switch (i5) {
                        case 9:
                            b81Var.G0();
                            break;
                        case 10:
                            o71 o71Var = b81Var.b0;
                            if (o71Var != null && !b81Var.O) {
                                long j7 = b81Var.K;
                                boolean z2 = j7 > 0;
                                long j8 = b81Var.L;
                                o71Var.b(j8 <= 0 ? 0.0f : j7 / j8, (b81Var.M <= 0 || j8 <= 0) ? 0.0f : (j8 - r8) / j8, z2);
                                break;
                            }
                            break;
                        case 11:
                            gg2 gg2Var = (gg2) view;
                            int i7 = w71Var.f;
                            boolean w0 = i7 < 0 ? b81Var.w0() : b81Var.d[i7];
                            String str2 = w71Var.d;
                            int[] iArr = b81Var.Y;
                            int i8 = w71Var.f;
                            if (i8 < 0) {
                                i8 = 9;
                            }
                            int i9 = iArr[i8];
                            if (i9 <= 0) {
                                r9 = 0;
                                format = String.format("<%.1f%%", Float.valueOf(1.0f));
                            } else {
                                r9 = 0;
                                format = String.format("%d%%", Integer.valueOf(i9));
                            }
                            SpannableString spannableString = new SpannableString(format);
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), r9, spannableString.length(), 33);
                            spannableString.setSpan(new wef(pm.o()), r9, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                            spannableStringBuilder.append("  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            gg2Var.e(spannableStringBuilder, pm.j0(w71Var.g, r9, r9), w0, w71Var.f >= 0 ? !w71Var.j : !b81Var.P, false);
                            int i10 = w71Var.h;
                            int i11 = eve.e7;
                            cg2 cg2Var = gg2Var.r;
                            if (cg2Var != null) {
                                cg2Var.b(i10, i10, i11);
                            }
                            gg2Var.setCollapsed(w71Var.f < 0 ? Boolean.valueOf(b81Var.P) : null);
                            if (w71Var.f == -1) {
                                gg2Var.d(new x71(this, (byte) 0), new s(this, gg2Var, (byte) 27));
                            } else {
                                gg2Var.d(null, null);
                            }
                            gg2Var.setPad(w71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            case 1:
                fg4 fg4Var = (fg4) eVar;
                ArrayList arrayList2 = fg4Var.T;
                ag4 ag4Var = (ag4) arrayList2.get(i);
                if (ag4Var != null) {
                    int i12 = i + 1;
                    boolean z3 = (i12 >= arrayList2.size() || (i3 = ((ag4) arrayList2.get(i12)).a) == 3 || i3 == 6) ? false : true;
                    int i13 = z89Var.f;
                    View view3 = z89Var.a;
                    if (i13 == 0) {
                        bh5 bh5Var2 = (bh5) view3;
                        boolean z4 = ag4Var.f;
                        String str3 = ag4Var.d;
                        if (!z4) {
                            bh5Var2.setText(str3);
                            break;
                        } else {
                            bh5Var2.setText(fg4.M0(0, str3, false));
                            break;
                        }
                    } else if (i13 == 1) {
                        vhf vhfVar = (vhf) view3;
                        String str4 = ag4Var.i;
                        if (str4 == null) {
                            long j9 = ag4Var.h;
                            if (j9 <= 0) {
                                CharSequence charSequence2 = null;
                                jlb O0 = fg4Var.getMessagesController().O0(Long.valueOf(-j9));
                                if (O0 != null) {
                                    if (lc2.Y(O0)) {
                                        M0 = md6.M0(2131751913, null);
                                    } else if (O0.participants_count != 0) {
                                        boolean V = lc2.V(O0);
                                        int i14 = O0.participants_count;
                                        M0 = V ? md6.H(',', "Subscribers", i14) : md6.H(',', "Members", i14);
                                        charSequence2 = null;
                                    } else if (lc2.t0(O0)) {
                                        charSequence2 = null;
                                        M0 = (!lc2.T(O0) || O0.megagroup) ? md6.M0(2131748244, null) : md6.M0(2131752247, null);
                                    } else if (!lc2.T(O0) || O0.megagroup) {
                                        charSequence2 = null;
                                        M0 = md6.M0(2131748247, null);
                                    } else {
                                        charSequence2 = null;
                                        M0 = md6.M0(2131752258, null);
                                    }
                                    vhfVar.e(O0, charSequence2, M0, z3);
                                    break;
                                }
                            } else {
                                w8d b22 = fg4Var.getMessagesController().b2(Long.valueOf(j9));
                                if (b22 != null) {
                                    if (b22.bot) {
                                        charSequence = null;
                                        M02 = md6.M0(2131753111, null);
                                    } else {
                                        charSequence = null;
                                        M02 = b22.contact ? md6.M0(2131750715, null) : md6.M0(2131750642, null);
                                    }
                                    vhfVar.e(b22, charSequence, M02, z3);
                                    break;
                                }
                            }
                        } else {
                            vhfVar.e(str4, ag4Var.d, null, z3);
                            break;
                        }
                    } else if (i13 == 4) {
                        rf4 rf4Var = (rf4) view3;
                        boolean z5 = ag4Var.l;
                        ImageView imageView = rf4Var.a;
                        TextView textView6 = rf4Var.b;
                        fwe.s(imageView, z5 ? eve.k7 : eve.i6, null, PorterDuff.Mode.MULTIPLY);
                        fwe.X(textView6, z5 ? eve.j7 : eve.k6, null);
                        int i15 = ag4Var.k;
                        String str5 = ag4Var.d;
                        ImageView imageView2 = rf4Var.a;
                        int i16 = md6.a0 ? -1 : 1;
                        if (i15 == 0) {
                            imageView2.setVisibility(8);
                        } else {
                            imageView2.setVisibility(0);
                            imageView2.setImageResource(i15);
                        }
                        if (md6.a0) {
                            ((ViewGroup.MarginLayoutParams) textView6.getLayoutParams()).rightMargin = pm.M(i15 == 0 ? 24.0f : 72.0f);
                        } else {
                            ((ViewGroup.MarginLayoutParams) textView6.getLayoutParams()).leftMargin = pm.M(i15 == 0 ? 24.0f : 72.0f);
                        }
                        textView6.setText(str5);
                        boolean z6 = (z3 || i15 == 0) ? false : true;
                        Boolean bool = rf4Var.e;
                        if (bool == null || bool.booleanValue() != z6) {
                            rf4Var.e = Boolean.valueOf(z6);
                            if (rf4Var.c == i15) {
                                textView6.clearAnimation();
                                textView6.animate().translationX(z6 ? pm.M(i16 * (-7)) : 0.0f).setDuration(180L).setInterpolator(q33.h).start();
                            } else {
                                textView6.setTranslationX(z6 ? pm.M(i16 * (-7)) : 0.0f);
                            }
                        }
                        rf4Var.d = z3;
                        rf4Var.setWillNotDraw(!z3);
                        rf4Var.c = i15;
                        break;
                    } else {
                        switch (i13) {
                            case 6:
                                ((mse) view3).setText(ag4Var.d);
                                break;
                            case 7:
                                ((vf4) view3).c(ag4Var.m, z3);
                                break;
                            case 8:
                                tf4 tf4Var = (tf4) view3;
                                if (tf4Var.c != z3) {
                                    tf4Var.c = z3;
                                    tf4Var.setWillNotDraw(!z3);
                                    break;
                                }
                                break;
                            case 9:
                                yf4 yf4Var = (yf4) view3;
                                fg4Var.M = yf4Var;
                                yf4Var.e(pn.cloneSpans(fg4Var.x, -1, yf4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                fg4Var.M.d(!fg4Var.getUserConfig().p() ? -1 : fg4Var.I, false);
                                fg4Var.M.setText(md6.M0(2131750540, null));
                                break;
                            case 10:
                                y68 y68Var = (y68) view3;
                                y68Var.setCloseAsLock(!fg4Var.getUserConfig().p());
                                y68Var.a(!fg4Var.getUserConfig().p() ? -1 : fg4Var.I, false);
                                y68Var.setOnColorClick(new aw1(this, y68Var, (byte) 23));
                                break;
                            case 11:
                                zf4 zf4Var = (zf4) view3;
                                fg4Var.N = zf4Var;
                                zf4Var.setText(ag4Var.d);
                                ek ekVar = zf4Var.r;
                                ekVar.setText(ag4Var.e);
                                ekVar.setOnClickListener(ag4Var.c);
                                break;
                        }
                    }
                }
                break;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) eVar;
                ArrayList arrayList3 = filtersSetupActivity.n;
                wh4 wh4Var = (wh4) arrayList3.get(i);
                if (wh4Var != null) {
                    int i17 = i + 1;
                    boolean z7 = i17 < arrayList3.size() && ((wh4) arrayList3.get(i17)).a != 3;
                    Object[] objArr = i17 >= arrayList3.size();
                    int i18 = z89Var.f;
                    View view4 = z89Var.a;
                    if (i18 == 0) {
                        ((bh5) view4).setText(wh4Var.c);
                        break;
                    } else if (i18 == 2) {
                        uh4 uh4Var = (uh4) view4;
                        xc7 xc7Var = wh4Var.d;
                        ImageView imageView3 = uh4Var.c;
                        nka nkaVar = uh4Var.a;
                        View view5 = uh4Var.f;
                        FiltersSetupActivity filtersSetupActivity2 = uh4Var.L;
                        xc7 xc7Var2 = uh4Var.y;
                        int i19 = xc7Var2 == null ? -1 : xc7Var2.a;
                        uh4Var.y = xc7Var;
                        int i20 = xc7Var == null ? -1 : xc7Var.a;
                        Object[] objArr2 = i19 != i20;
                        int i21 = filtersSetupActivity2.getMessagesController().s4 ? xc7Var.m : -1;
                        if (i21 < 0 || xc7Var.m == uh4Var.e) {
                            i4 = 0;
                        } else {
                            int M = pm.M(22.0f);
                            int[] iArr2 = eve.l8;
                            uh4Var.e = i21;
                            i4 = 0;
                            ShapeDrawable I = eve.I(M, filtersSetupActivity2.getThemedColor(iArr2[i21 % iArr2.length]));
                            uh4Var.e = i21;
                            fwe.B(view5, I, fwe.M(iArr2[i21 % iArr2.length]), filtersSetupActivity2.getResourceProvider());
                        }
                        if (i21 != uh4Var.d) {
                            ValueAnimator valueAnimator3 = uh4Var.H;
                            if (valueAnimator3 != null) {
                                valueAnimator3.cancel();
                            }
                            if (i19 == i20) {
                                float alpha = imageView3.getAlpha();
                                float f5 = i21 >= 0 ? 0.0f : 1.0f;
                                float[] fArr = new float[2];
                                fArr[i4] = alpha;
                                fArr[1] = f5;
                                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr);
                                uh4Var.H = ofFloat3;
                                ofFloat3.addUpdateListener(new v94((Object) uh4Var, (byte) 8));
                                uh4Var.H.setInterpolator(q33.h);
                                uh4Var.H.setDuration(340L);
                                uh4Var.H.setStartDelay(i21 >= 0 ? Math.max(i4, filtersSetupActivity2.w - i) * 27 : Math.max(i4, i - filtersSetupActivity2.s) * 27);
                                uh4Var.H.start();
                            } else {
                                imageView3.setScaleX(i21 >= 0 ? 0.5f : 1.0f);
                                imageView3.setScaleY(i21 >= 0 ? 0.5f : 1.0f);
                                imageView3.setAlpha(i21 >= 0 ? 0.0f : 1.0f);
                                view5.setScaleX(i21 >= 0 ? 1.0f : 0.5f);
                                view5.setScaleY(i21 >= 0 ? 1.0f : 0.5f);
                                view5.setAlpha(i21 >= 0 ? 1.0f : 0.0f);
                            }
                            uh4Var.d = i21;
                        }
                        uh4Var.n.setVisibility(xc7Var.c() ? 0 : 8);
                        StringBuilder sb = new StringBuilder();
                        if (!xc7Var.d()) {
                            int i22 = xc7Var.g;
                            int i23 = rd7.B5;
                            if ((i22 & 31) != 31) {
                                if ((i22 & 1) != 0) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131750714, null));
                                }
                                if ((xc7Var.g & 2) != 0) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131750641, null));
                                }
                                if ((xc7Var.g & 4) != 0) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131750697, null));
                                }
                                if ((xc7Var.g & 8) != 0) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131750723, null));
                                }
                                if ((xc7Var.g & 16) != 0) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.M0(2131750724, null));
                                }
                                if (xc7Var.h.isEmpty() || !xc7Var.i.isEmpty()) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(md6.G(xc7Var.i.size() + xc7Var.h.size(), "Exception", new Object[0]));
                                }
                                if (sb.length() != 0) {
                                    str = null;
                                    sb.append(md6.M0(2131750649, null));
                                } else {
                                    str = null;
                                }
                                String str6 = xc7Var.b;
                                if (xc7Var.d()) {
                                    str6 = md6.M0(2131750730, str);
                                }
                                if (objArr2 == false) {
                                    uh4Var.x = uh4Var.y.p ? 1.0f : 0.0f;
                                }
                                Spannable Q5 = n57.Q5(b50.f(nkaVar, str6, false, null, 0), xc7Var.c, nkaVar.getPaint().getFontMetricsInt(), false);
                                nkaVar.setEmojiCacheType(!xc7Var.n ? 26 : 0);
                                nkaVar.l(Q5, false);
                                uh4Var.b.setText(sb);
                                uh4Var.w = z7;
                                d = xc7Var.d();
                                ImageView imageView4 = uh4Var.h;
                                if (d) {
                                    imageView4.setVisibility(0);
                                } else {
                                    imageView4.setVisibility(8);
                                }
                                uh4Var.invalidate();
                                break;
                            }
                        }
                        sb.append(md6.M0(2131750730, null));
                        if (xc7Var.h.isEmpty()) {
                        }
                        if (sb.length() != 0) {
                        }
                        sb.append(md6.G(xc7Var.i.size() + xc7Var.h.size(), "Exception", new Object[0]));
                        if (sb.length() != 0) {
                        }
                        String str62 = xc7Var.b;
                        if (xc7Var.d()) {
                        }
                        if (objArr2 == false) {
                        }
                        Spannable Q52 = n57.Q5(b50.f(nkaVar, str62, false, null, 0), xc7Var.c, nkaVar.getPaint().getFontMetricsInt(), false);
                        nkaVar.setEmojiCacheType(!xc7Var.n ? 26 : 0);
                        nkaVar.l(Q52, false);
                        uh4Var.b.setText(sb);
                        uh4Var.w = z7;
                        d = xc7Var.d();
                        ImageView imageView42 = uh4Var.h;
                        if (d) {
                        }
                        uh4Var.invalidate();
                    } else if (i18 == 3) {
                        mse mseVar = (mse) view4;
                        if (TextUtils.isEmpty(wh4Var.c)) {
                            mseVar.setText(null);
                            mseVar.setFixedSize(12);
                        } else {
                            mseVar.setFixedSize(0);
                            mseVar.setText(wh4Var.c);
                        }
                        mseVar.setBottomPadding(objArr != false ? 32 : 17);
                        break;
                    } else if (i18 == 4) {
                        zh4 zh4Var = (zh4) view4;
                        Context context = this.e;
                        Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                        Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                        int v0 = eve.v0(null, eve.H6, false);
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                        drawable2.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.e7, false), mode));
                        mm2 mm2Var = new mm2(drawable, drawable2);
                        zh4Var.a.l(((Object) wh4Var.c) + "", false);
                        zh4Var.b.setImageDrawable(mm2Var);
                        break;
                    } else if (i18 == 5) {
                        yh4 yh4Var = (yh4) view4;
                        mrb mrbVar = wh4Var.e;
                        yh4Var.d = z7;
                        yh4Var.e = mrbVar;
                        yh4Var.setWillNotDraw(!z7);
                        yh4Var.a.setText(mrbVar.filter.title.text);
                        yh4Var.b.setText(mrbVar.description);
                        break;
                    } else if (i18 == 6) {
                        ase aseVar = (ase) view4;
                        aseVar.f(wh4Var.c, filtersSetupActivity.getMessagesController().s4, z7);
                        aseVar.setCheckBoxIcon(filtersSetupActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList4 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList4.size()) {
                    qs7 qs7Var = (qs7) arrayList4.get(i);
                    int i24 = i + 1;
                    boolean z8 = i24 < arrayList4.size() && ((qs7) arrayList4.get(i24)).a != 4;
                    int i25 = z89Var.f;
                    View view6 = z89Var.a;
                    switch (i25) {
                        case 0:
                            ((bh5) view6).setText(qs7Var.e);
                            break;
                        case 1:
                            ((ase) view6).f(String.valueOf(qs7Var.e), qs7Var.i, z8);
                            break;
                        case 2:
                            ((vhf) view6).f(qs7Var.g, null, z8);
                            break;
                        case 3:
                            ((cse) view6).b(qs7Var.h, String.valueOf(qs7Var.e), z8);
                            break;
                        case 4:
                            mse mseVar2 = (mse) view6;
                            if (qs7Var.e != null) {
                                mseVar2.setFixedSize(0);
                                mseVar2.setText(qs7Var.e);
                                break;
                            } else {
                                mseVar2.setFixedSize(12);
                                mseVar2.setText(null);
                                break;
                            }
                        case 5:
                            ((tte) view6).c(qs7Var.e, qs7Var.f, false, z8);
                            break;
                        case 6:
                            vr7 vr7Var = (vr7) view6;
                            vr7Var.setDrawLine(true);
                            vr7Var.setChecked(qs7Var.i);
                            vr7Var.b(qs7Var.e, qs7Var.f, qs7Var.d, qs7Var.i, 0, false, z8, true);
                            break;
                        case 7:
                            wre wreVar2 = (wre) view6;
                            if (qs7Var.d != 0) {
                                wreVar2.g(eve.p6, eve.o6);
                                wreVar2.o(qs7Var.d, String.valueOf(qs7Var.e), z8);
                                break;
                            } else {
                                wreVar2.g(-1, eve.j7);
                                wreVar2.k(String.valueOf(qs7Var.e), z8);
                                break;
                            }
                        case 8:
                            ps7 ps7Var = (ps7) view6;
                            ps7Var.g(eve.p6, eve.o6);
                            String str7 = qs7Var.e;
                            qm8.u(ps7Var.e0.animate().rotation(qs7Var.d == 1 ? 0.0f : 180.0f), q33.h, 340L);
                            ps7Var.k(str7, z8);
                            break;
                    }
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        ave aveVar;
        int i2;
        View view2;
        int i3;
        int i4;
        int i5;
        ave aveVar2;
        ave aveVar3;
        FrameLayout frameLayout;
        ave aveVar4;
        FrameLayout vr7Var;
        byte b = this.d;
        byte b2 = 19;
        Context context = this.e;
        e eVar = this.f;
        byte b3 = 5;
        switch (b) {
            case 0:
                b81 b81Var = (b81) eVar;
                if (i != 0) {
                    byte b4 = 26;
                    switch (i) {
                        case 2:
                            q2b q2bVar = new q2b(context);
                            Paint paint = new Paint(1);
                            q2bVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            q2bVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            q2bVar.c = paint4;
                            q2bVar.d = new Paint();
                            af1 af1Var = new af1(jq7.w3, jq7.d4);
                            q2bVar.P = af1Var;
                            q2bVar.setWillNotDraw(false);
                            af1Var.k = false;
                            paint.setStrokeWidth(pm.M(6.0f));
                            paint2.setStrokeWidth(pm.M(6.0f));
                            paint3.setStrokeWidth(pm.M(6.0f));
                            paint4.setStrokeWidth(pm.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            zf8 zf8Var = new zf8((byte) 16, context, q2bVar);
                            q2bVar.f = zf8Var;
                            q2bVar.addView(zf8Var, f2i.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            q2bVar.addView(linearLayout, f2i.c(-2.0f, -1));
                            eg8 eg8Var = new eg8(context, (byte) 19);
                            linearLayout.addView(eg8Var, f2i.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            q2bVar.w = textView;
                            int i6 = eve.s6;
                            fwe.X(textView, i6, null);
                            String M0 = md6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                mi4 mi4Var = new mi4(textView);
                                q2bVar.M = mi4Var;
                                mi4Var.s0(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            q2bVar.h = textView2;
                            textView2.setCompoundDrawablePadding(pm.M(6.0f));
                            fwe.X(textView2, i6, null);
                            TextView textView3 = new TextView(context);
                            q2bVar.n = textView3;
                            textView3.setCompoundDrawablePadding(pm.M(6.0f));
                            fwe.X(textView3, i6, null);
                            TextView textView4 = new TextView(context);
                            q2bVar.r = textView4;
                            textView4.setCompoundDrawablePadding(pm.M(6.0f));
                            fwe.X(textView4, i6, null);
                            TextView textView5 = new TextView(context);
                            q2bVar.s = textView5;
                            textView5.setCompoundDrawablePadding(pm.M(6.0f));
                            fwe.X(textView5, i6, null);
                            q2bVar.y = eve.v0(null, eve.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), q2bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pm.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), im2.p(q2bVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pm.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), im2.p(q2bVar.y, jq7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pm.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(eve.I(pm.M(10.0f), q2bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pm.M(6.0f));
                            eg8Var.addView(textView, f2i.c(-2.0f, -2));
                            eg8Var.addView(textView3, f2i.c(-2.0f, -2));
                            eg8Var.addView(textView2, f2i.c(-2.0f, -2));
                            eg8Var.addView(textView5, f2i.c(-2.0f, -2));
                            eg8Var.addView(textView4, f2i.c(-2.0f, -2));
                            View view3 = new View(q2bVar.getContext());
                            q2bVar.x = view3;
                            linearLayout.addView(view3, f2i.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            fwe.h(eve.X6, null, view3);
                            tte tteVar = new tte(q2bVar.getContext());
                            q2bVar.H = tteVar;
                            linearLayout.addView(tteVar, f2i.o(-1, -2));
                            view = q2bVar;
                            break;
                        case 3:
                            view = new bh5(context);
                            break;
                        case 4:
                            jla jlaVar = new jla(context, null);
                            jlaVar.setCallback(new gn0((byte) 17));
                            int i7 = yda.E;
                            jlaVar.b(i7 == 3 ? 0 : i7 + 1, null, md6.G(3, "Days", new Object[0]), md6.G(1, "Weeks", new Object[0]), md6.G(1, "Months", new Object[0]), md6.M0(2131748701, null));
                            view = jlaVar;
                            break;
                        case 5:
                            view = new a81(b81Var.getParentActivity(), b81Var.getResourceProvider());
                            break;
                        case 6:
                            fl4 fl4Var = new fl4(b81Var.getParentActivity(), null);
                            fl4Var.setIsSingleCell(true);
                            fl4Var.setItemsCount(3);
                            fl4Var.setIgnoreHeightCheck(true);
                            fl4Var.setViewType(25);
                            view = fl4Var;
                            break;
                        case 7:
                            view = new wre(context);
                            break;
                        case 8:
                            ria riaVar = b81Var.f0;
                            riaVar.getClass();
                            View zf8Var2 = new zf8((byte) 13, context, riaVar);
                            zf8Var2.setTag(-33024);
                            zf8Var2.setLayoutParams(new l89(-1, -1));
                            view = zf8Var2;
                            break;
                        case 9:
                            y71 y71Var = new y71(this, context);
                            b81Var.a0 = y71Var;
                            y71Var.setTag(-33024);
                            view = y71Var;
                            break;
                        case 10:
                            o71 o71Var = new o71(b81Var, context);
                            b81Var.b0 = o71Var;
                            o71Var.setTag(-33024);
                            view = o71Var;
                            break;
                        case 11:
                            view = new gg2(4, 21, b81Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            fl4 fl4Var2 = new fl4(b81Var.getParentActivity(), null);
                            fl4Var2.setIsSingleCell(true);
                            fl4Var2.setItemsCount(1);
                            fl4Var2.setIgnoreHeightCheck(true);
                            fl4Var2.setViewType(26);
                            view = fl4Var2;
                            break;
                        case 13:
                            s71 s71Var = new s71(b81Var, context);
                            b81Var.c0 = s71Var;
                            view = s71Var;
                            break;
                        case 14:
                            jla jlaVar2 = new jla(context, null);
                            float f = ((int) ((b81Var.L / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.valueOf(ConnectionsManager.DEFAULT_DATACENTER_ID));
                            String[] strArr = new String[arrayList.size()];
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                if (((Integer) arrayList.get(i8)).intValue() == 1) {
                                    strArr[i8] = "300 MB";
                                } else if (((Integer) arrayList.get(i8)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i8] = md6.M0(2131747738, null);
                                } else {
                                    strArr[i8] = String.format("%d GB", arrayList.get(i8));
                                }
                            }
                            jlaVar2.setCallback(new tf0(arrayList, b4));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(yda.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            jlaVar2.b(indexOf2, null, strArr);
                            view = jlaVar2;
                            break;
                        default:
                            view = new mse(context);
                            break;
                    }
                } else {
                    view = new tte(context);
                }
                return new k79(view);
            case 1:
                fg4 fg4Var = (fg4) eVar;
                switch (i) {
                    case 0:
                        view2 = new bh5(context, 22);
                        break;
                    case 1:
                        vhf vhfVar = new vhf(context, 6, 0, false);
                        vhfVar.setSelfAsSavedMessages(true);
                        view2 = vhfVar;
                        break;
                    case 2:
                        gla glaVar = (gla) fg4Var.fragmentView;
                        String M02 = md6.M0(2131750655, null);
                        aveVar = ((e) fg4Var).resourceProvider;
                        cg4 cg4Var = new cg4(this.e, glaVar, M02, false, 12, aveVar);
                        fg4Var.O = cg4Var;
                        cg4Var.r = false;
                        cg4Var.s = true;
                        bu3 bu3Var = cg4Var.b;
                        bu3Var.getEditText().setEmojiColor(Integer.valueOf(fg4Var.getThemedColor(eve.xi)));
                        bu3Var.setEmojiViewCacheType(25);
                        bu3Var.setText(fg4Var.x);
                        i2 = ((e) fg4Var).currentAccount;
                        en.r(i2, fg4Var.y);
                        ou3 editText = bu3Var.getEditText();
                        editText.addTextChangedListener(new tj());
                        editText.addTextChangedListener(new u(this, (byte) 28));
                        editText.setPadding(pm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                        bu3Var.getEditText().setImeOptions(268435462);
                        view2 = cg4Var;
                        break;
                    case 3:
                        view2 = new uba(context, (s98) null);
                        break;
                    case 4:
                        rf4 rf4Var = new rf4(context);
                        rf4Var.d = true;
                        rf4Var.e = null;
                        ImageView imageView = new ImageView(context);
                        rf4Var.a = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        rf4Var.addView(imageView, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                        TextView textView6 = new TextView(context);
                        rf4Var.b = textView6;
                        textView6.setTextSize(1, 16.0f);
                        textView6.setLines(1);
                        textView6.setSingleLine();
                        int i9 = 24;
                        if (md6.a0) {
                            i3 = 24;
                            i9 = 0;
                        } else {
                            i3 = 0;
                        }
                        textView6.setPadding(i3, 0, i9, 0);
                        textView6.setGravity(md6.a0 ? 5 : 3);
                        boolean z = md6.a0;
                        rf4Var.addView(textView6, f2i.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                        view2 = rf4Var;
                        break;
                    case 5:
                        ke keVar = new ke(context, (byte) 23);
                        p39 p39Var = new p39(context);
                        keVar.b = p39Var;
                        p39Var.f(R.raw.filter_new, 100, 100, null);
                        p39Var.setScaleType(ImageView.ScaleType.CENTER);
                        p39Var.d();
                        keVar.addView(p39Var, f2i.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                        p39Var.setOnClickListener(new af3(keVar, (byte) 15));
                        view2 = keVar;
                        break;
                    case 6:
                    default:
                        view2 = new mse(context);
                        break;
                    case 7:
                        i4 = ((e) fg4Var).currentAccount;
                        view2 = new vf4(this, this.e, fg4Var, i4, fg4Var.r.a);
                        break;
                    case 8:
                        view2 = new tf4(context);
                        break;
                    case 9:
                        view2 = new yf4(fg4Var, context);
                        break;
                    case 10:
                        Activity parentActivity = fg4Var.getParentActivity();
                        i5 = ((e) fg4Var).currentAccount;
                        aveVar2 = ((e) fg4Var).resourceProvider;
                        view2 = new y68(2, i5, aveVar2, parentActivity);
                        break;
                    case 11:
                        aveVar3 = ((e) fg4Var).resourceProvider;
                        view2 = new zf4(context, aveVar3);
                        break;
                }
                return new k79(view2);
            case 2:
                if (i == 0) {
                    frameLayout = new bh5(context);
                } else if (i == 1) {
                    SpannableStringBuilder X2 = pm.X2(md6.a0(null, null, 2131751638, new Object[0]));
                    vh4 vh4Var = new vh4(context);
                    p39 p39Var2 = new p39(context);
                    vh4Var.a = p39Var2;
                    p39Var2.f(R.raw.filters, 90, 90, null);
                    p39Var2.setScaleType(ImageView.ScaleType.CENTER);
                    p39Var2.d();
                    p39Var2.setImportantForAccessibility(2);
                    vh4Var.addView(p39Var2, f2i.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                    p39Var2.setOnClickListener(new af3(vh4Var, b2));
                    TextView textView7 = new TextView(context);
                    fwe.X(textView7, eve.v6, null);
                    textView7.setTextSize(1, 14.0f);
                    textView7.setGravity(17);
                    textView7.setText(X2);
                    vh4Var.addView(textView7, f2i.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                    frameLayout = vh4Var;
                } else if (i == 2) {
                    uh4 uh4Var = new uh4((FiltersSetupActivity) eVar, context);
                    uh4Var.setOnReorderButtonTouchListener(new h8(this, uh4Var, b3));
                    uh4Var.setOnOptionsClick(new af3(this, (byte) 20));
                    frameLayout = uh4Var;
                } else if (i == 3) {
                    frameLayout = new mse(context);
                } else if (i == 4) {
                    zh4 zh4Var = new zh4(context);
                    nka nkaVar = new nka(context);
                    zh4Var.a = nkaVar;
                    nkaVar.setTextSize(16);
                    nkaVar.setGravity(md6.a0 ? 5 : 3);
                    int i10 = eve.i6;
                    fwe.W(nkaVar, i10, null);
                    nkaVar.setTag(Integer.valueOf(i10));
                    zh4Var.addView(nkaVar);
                    ImageView imageView2 = new ImageView(context);
                    zh4Var.b = imageView2;
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    zh4Var.addView(imageView2);
                    frameLayout = zh4Var;
                } else if (i != 6) {
                    yh4 yh4Var = new yh4(context);
                    TextView textView8 = new TextView(context);
                    yh4Var.a = textView8;
                    fwe.X(textView8, eve.A6, null);
                    qm8.x(textView8, 1, 16.0f, 1, 1);
                    textView8.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView8.setEllipsize(truncateAt);
                    textView8.setGravity(md6.a0 ? 5 : 3);
                    yh4Var.addView(textView8, f2i.d(-2, -2.0f, md6.a0 ? 5 : 3, 22.0f, 10.0f, 22.0f, 0.0f));
                    TextView textView9 = new TextView(context);
                    yh4Var.b = textView9;
                    fwe.X(textView9, eve.t6, null);
                    qm8.x(textView9, 1, 13.0f, 1, 1);
                    textView9.setSingleLine(true);
                    textView9.setEllipsize(truncateAt);
                    textView9.setGravity(md6.a0 ? 5 : 3);
                    yh4Var.addView(textView9, f2i.d(-2, -2.0f, md6.a0 ? 5 : 3, 22.0f, 35.0f, 22.0f, 0.0f));
                    nx8 nx8Var = new nx8(context);
                    yh4Var.c = nx8Var;
                    nx8Var.setText(md6.M0(2131754479, null));
                    fwe.X(nx8Var, eve.Bi, null);
                    nx8Var.setProgressColor(eve.v0(null, eve.wi, false));
                    int i11 = eve.xi;
                    int v0 = eve.v0(null, i11, false);
                    eve.v0(null, eve.zi, false);
                    nx8Var.setBackground(wue.e(v0, 14.0f));
                    Drawable background = nx8Var.getBackground();
                    bwe M = fwe.M(i11);
                    nx8Var.setBackground(background);
                    fwe.j(nx8Var, background, M, null, null);
                    yh4Var.addView(nx8Var, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                    yh4Var.setAddOnClickListener(new sf3(this, yh4Var, (byte) 12));
                    frameLayout = yh4Var;
                } else {
                    frameLayout = new ase(context);
                }
                return new k79(frameLayout);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        vr7Var = new bh5(context);
                        break;
                    case 1:
                        vr7Var = new ase(context);
                        break;
                    case 2:
                        vr7Var = new vhf(context, 6, 0, false);
                        break;
                    case 3:
                        vr7Var = new cse(context, null);
                        break;
                    case 4:
                        vr7Var = new mse(context);
                        break;
                    case 5:
                        vr7Var = new tte(context);
                        break;
                    case 6:
                        aveVar4 = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        vr7Var = new vr7(21, 64, aveVar4, this.e, true);
                        break;
                    case 7:
                    default:
                        vr7Var = new wre(context);
                        break;
                    case 8:
                        ps7 ps7Var = new ps7(context);
                        ImageView imageView3 = new ImageView(context);
                        ps7Var.e0 = imageView3;
                        imageView3.setScaleType(ImageView.ScaleType.CENTER);
                        fwe.s(imageView3, eve.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView3.setImageResource(R.drawable.msg_expand);
                        ps7Var.addView(imageView3, f2i.d(24, 24.0f, (md6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        vr7Var = ps7Var;
                        break;
                }
                return new k79(vr7Var);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        boolean y;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 1:
                int i = z89Var.f;
                if (i != 2 && i == 9) {
                    fg4 fg4Var = (fg4) eVar;
                    ((yf4) z89Var.a).e(pn.cloneSpans(fg4Var.x, -1, fg4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    break;
                }
                break;
            case 3:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                int i2 = notificationsCustomSettingsActivity.s;
                if (i2 == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i2 == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        y = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        y = notificationsCustomSettingsActivity.getNotificationsController().y(i2);
                    }
                    int b2 = z89Var.b();
                    View view = z89Var.a;
                    qs7 qs7Var = (b2 < 0 || b2 >= arrayList3.size()) ? null : (qs7) arrayList3.get(b2);
                    if (qs7Var == null || qs7Var.c != 102) {
                        int i3 = z89Var.f;
                        if (i3 == 0) {
                            ((bh5) view).a(null, y);
                            break;
                        } else if (i3 == 1) {
                            ((ase) view).e(null, y);
                            break;
                        } else if (i3 == 3) {
                            ((cse) view).a(null, y);
                            break;
                        } else if (i3 == 5) {
                            ((tte) view).a(null, y);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // d89
    public final void z(z89 z89Var) {
        switch (this.d) {
            case 1:
                if (z89Var.f == 2) {
                    eu3 eu3Var = (eu3) z89Var.a;
                    eu3Var.b.m(true);
                    eu3Var.b.l();
                    break;
                }
                break;
        }
    }
}
