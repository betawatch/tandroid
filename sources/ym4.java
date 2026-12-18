// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ym4 extends oa {
    public final Context d;
    public final /* synthetic */ bn4 e;

    public ym4(bn4 bn4Var, Context context) {
        this.e = bn4Var;
        this.d = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // gn9
    public final int b() {
        return this.e.T.size();
    }

    @Override // gn9
    public final int d(int i) {
        tm4 tm4Var = (tm4) this.e.T.get(i);
        if (tm4Var == null) {
            return 3;
        }
        return tm4Var.a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String M0;
        int i2;
        bn4 bn4Var = this.e;
        ArrayList arrayList = bn4Var.T;
        tm4 tm4Var = (tm4) arrayList.get(i);
        if (tm4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((tm4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = co9Var.f;
            View view = co9Var.a;
            if (i4 == 0) {
                qq5 qq5Var = (qq5) view;
                boolean z3 = tm4Var.f;
                String str = tm4Var.d;
                if (z3) {
                    qq5Var.setText(bn4.M0(0, str, false));
                    return;
                } else {
                    qq5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                wtc wtcVar = (wtc) view;
                String str2 = tm4Var.i;
                if (str2 != null) {
                    wtcVar.d(str2, tm4Var.d, null, z2);
                    return;
                }
                long j = tm4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = bn4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        wtcVar.d(X1, null, X1.bot ? on6.M0(2131753143, null) : X1.contact ? on6.M0(2131750751, null) : on6.M0(2131750678, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = bn4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (dg2.Y(M02)) {
                        M0 = on6.M0(2131751949, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = dg2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? on6.H(',', "Subscribers", i5) : on6.H(',', "Members", i5);
                    } else {
                        M0 = !dg2.t0(M02) ? (!dg2.T(M02) || M02.megagroup) ? on6.M0(2131748323, null) : on6.M0(2131752293, null) : (!dg2.T(M02) || M02.megagroup) ? on6.M0(2131748320, null) : on6.M0(2131752282, null);
                    }
                    wtcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((r3c) view).setText(tm4Var.d);
                        break;
                    case 7:
                        ((vm4) view).e(tm4Var.m, z2);
                        break;
                    case 8:
                        lm4 lm4Var = (lm4) view;
                        if (lm4Var.c != z2) {
                            lm4Var.c = z2;
                            lm4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        rm4 rm4Var = (rm4) view;
                        bn4Var.M = rm4Var;
                        rm4Var.e(cn.cloneSpans(bn4Var.x, -1, rm4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        bn4Var.M.d(bn4Var.getUserConfig().p() ? bn4Var.I : -1, false);
                        bn4Var.M.setText(on6.M0(2131750576, null));
                        break;
                    case 10:
                        mj8 mj8Var = (mj8) view;
                        mj8Var.setCloseAsLock(!bn4Var.getUserConfig().p());
                        mj8Var.a(bn4Var.getUserConfig().p() ? bn4Var.I : -1, false);
                        mj8Var.setOnColorClick(new py1(this, mj8Var, (byte) 22));
                        break;
                    case 11:
                        sm4 sm4Var = (sm4) view;
                        bn4Var.N = sm4Var;
                        sm4Var.setText(tm4Var.d);
                        nj njVar = sm4Var.r;
                        njVar.setText(tm4Var.e);
                        njVar.setOnClickListener(tm4Var.c);
                        break;
                }
                return;
            }
            jm4 jm4Var = (jm4) view;
            boolean z4 = tm4Var.l;
            ImageView imageView = jm4Var.a;
            TextView textView = jm4Var.b;
            m7c.s(imageView, z4 ? j6c.k7 : j6c.i6, null, PorterDuff.Mode.MULTIPLY);
            m7c.X(textView, z4 ? j6c.j7 : j6c.k6, null);
            int i6 = tm4Var.k;
            String str3 = tm4Var.d;
            ImageView imageView2 = jm4Var.a;
            int i7 = on6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (on6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = cm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = cm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = jm4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                jm4Var.e = Boolean.valueOf(z);
                if (jm4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? cm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(i83.h).start();
                } else {
                    textView.setTranslationX(z ? cm.M(i7 * (-7)) : 0.0f);
                }
            }
            jm4Var.d = z2;
            jm4Var.setWillNotDraw(!z2);
            jm4Var.c = i6;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        f6c f6cVar2;
        f6c f6cVar3;
        Context context = this.d;
        bn4 bn4Var = this.e;
        switch (i) {
            case 0:
                view2 = new qq5(context, 22);
                view = view2;
                break;
            case 1:
                wtc wtcVar = new wtc(context, 6, 0, false);
                wtcVar.setSelfAsSavedMessages(true);
                view = wtcVar;
                break;
            case 2:
                l4b l4bVar = (l4b) bn4Var.fragmentView;
                String M0 = on6.M0(2131750691, null);
                f6cVar = ((e) bn4Var).resourceProvider;
                wm4 wm4Var = new wm4(this.d, l4bVar, M0, false, 12, f6cVar);
                bn4Var.O = wm4Var;
                wm4Var.r = false;
                wm4Var.s = true;
                zy3 zy3Var = wm4Var.b;
                zy3Var.getEditText().setEmojiColor(Integer.valueOf(bn4Var.getThemedColor(j6c.xi)));
                zy3Var.setEmojiViewCacheType(25);
                zy3Var.setText(bn4Var.x);
                i2 = ((e) bn4Var).currentAccount;
                rm.r(i2, bn4Var.y);
                lz3 editText = zy3Var.getEditText();
                editText.addTextChangedListener(new bj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(cm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                zy3Var.getEditText().setImeOptions(268435462);
                view = wm4Var;
                break;
            case 3:
                view = new aua(context, (le9) null);
                break;
            case 4:
                jm4 jm4Var = new jm4(context);
                jm4Var.d = true;
                jm4Var.e = null;
                ImageView imageView = new ImageView(context);
                jm4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                jm4Var.addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                jm4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (on6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(on6.a0 ? 5 : 3);
                boolean z = on6.a0;
                jm4Var.addView(textView, zdf.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = jm4Var;
                break;
            case 5:
                ld ldVar = new ld(context, (byte) 22);
                ei9 ei9Var = new ei9(context);
                ldVar.b = ei9Var;
                ei9Var.f(R.raw.filter_new, 100, 100, null);
                ei9Var.setScaleType(ImageView.ScaleType.CENTER);
                ei9Var.d();
                ldVar.addView(ei9Var, zdf.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                ei9Var.setOnClickListener(new kk3(ldVar, (byte) 14));
                view2 = ldVar;
                view = view2;
                break;
            case 6:
            default:
                view = new r3c(context);
                break;
            case 7:
                i4 = ((e) bn4Var).currentAccount;
                view = new xm4(this, this.d, bn4Var, i4, bn4Var.r.a);
                break;
            case 8:
                view = new lm4(context);
                break;
            case 9:
                view = new rm4(bn4Var, context);
                break;
            case 10:
                Activity parentActivity = bn4Var.getParentActivity();
                i5 = ((e) bn4Var).currentAccount;
                f6cVar2 = ((e) bn4Var).resourceProvider;
                view = new mj8(2, i5, f6cVar2, parentActivity);
                break;
            case 11:
                f6cVar3 = ((e) bn4Var).resourceProvider;
                view = new sm4(context, f6cVar3);
                break;
        }
        return new lm9(view);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int i = co9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        rm4 rm4Var = (rm4) co9Var.a;
        bn4 bn4Var = this.e;
        rm4Var.e(cn.cloneSpans(bn4Var.x, -1, bn4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // gn9
    public final void z(co9 co9Var) {
        if (co9Var.f == 2) {
            cz3 cz3Var = (cz3) co9Var.a;
            cz3Var.b.m(true);
            cz3Var.b.l();
        }
    }
}
