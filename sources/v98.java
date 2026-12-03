// default package

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v98 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ v98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder U2;
        boolean z;
        wbb wbbVar;
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ta8 ta8Var = ob8Var.W0;
                TL_stories.StoryItem storyItem = ob8Var.I1.a;
                if (storyItem != null) {
                    if (ob8Var.w1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = ob8Var.w2;
                        ob8Var.z0(isEmpty ? new qfb(3, i, new ArrayList()) : new qfb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (ob8Var.z0 == null) {
                            gk5 gk5Var = new gk5(ob8Var.getContext(), 1);
                            gk5Var.q(true);
                            gk5Var.L = Layout.Alignment.ALIGN_CENTER;
                            gk5Var.r0 = new u98(ob8Var, (byte) 9);
                            ob8Var.z0 = gk5Var;
                            gk5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            ta8Var.addView(ob8Var.z0, sye.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = ah7.s1(ob8Var.w2).X1(Long.valueOf(ob8Var.v1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                ob8Var.z0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                U2 = pl.U2(qf6.a0("StoryCloseFriendsHint", null, 2131744343, str));
                            } else if (storyItem.contacts) {
                                ob8Var.z0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                U2 = pl.U2(qf6.a0("StoryContactsHint", null, 2131744339, str));
                                z = false;
                                CharSequence m = tx3.m(U2, ob8Var.z0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                gk5 gk5Var2 = ob8Var.z0;
                                gk5Var2.h = !z ? gk5.a(m, gk5Var2.getTextPaint()) : ta8Var.getMeasuredWidth();
                                ob8Var.z0.u(m);
                                ob8Var.z0.o(1.0f, (-(ta8Var.getWidth() - ob8Var.w0.getCenterX())) / pl.p);
                                hib hibVar = ((yhb) ob8Var.K1).d;
                                hibVar.i1 = true;
                                hibVar.U();
                                if (ob8Var.z0.W) {
                                    wx0.e.a();
                                }
                                ob8Var.z0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                ob8Var.z0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                U2 = pl.U2(qf6.a0("StorySelectedContactsHint", null, 2131744116, str));
                            }
                            z = true;
                            CharSequence m2 = tx3.m(U2, ob8Var.z0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            gk5 gk5Var22 = ob8Var.z0;
                            gk5Var22.h = !z ? gk5.a(m2, gk5Var22.getTextPaint()) : ta8Var.getMeasuredWidth();
                            ob8Var.z0.u(m2);
                            ob8Var.z0.o(1.0f, (-(ta8Var.getWidth() - ob8Var.w0.getCenterX())) / pl.p);
                            hib hibVar2 = ((yhb) ob8Var.K1).d;
                            hibVar2.i1 = true;
                            hibVar2.U();
                            if (ob8Var.z0.W) {
                            }
                            ob8Var.z0.w();
                        }
                    }
                }
                break;
            case 1:
                xa8 xa8Var = ob8Var.E0;
                boolean z2 = xa8Var.v0;
                isb isbVar = xa8Var.W;
                if (!z2) {
                    ob8Var.b3 = true;
                    xa8Var.E(false);
                    break;
                } else if (!isbVar.w()) {
                    xa8Var.D();
                    break;
                } else if (isbVar.w() && Math.abs(xa8Var.g0 - xa8Var.i0) < pl.e && Math.abs(xa8Var.h0 - xa8Var.j0) < pl.e) {
                    lsb lsbVar = isbVar.m(xa8Var.getContext()).r;
                    lsbVar.k();
                    if (!lsbVar.i && lsbVar.e) {
                        lsbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                ob8Var.V0(true);
                break;
            case 3:
                ob8Var.d1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = ob8Var.I1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    ob8Var.f0(new u98(ob8Var, (byte) 10));
                    break;
                } else {
                    ob8Var.G0(null);
                    break;
                }
                break;
            case 5:
                ob8Var.F0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = e21.a;
                a.q();
                l11.u(ob8Var.getContext(), e21.g);
                break;
            case 7:
                nb8 nb8Var = ob8Var.I1;
                if (nb8Var != null && (wbbVar = nb8Var.b) != null) {
                    wbbVar.J = false;
                    wbbVar.d = false;
                    wbbVar.h = 0.0f;
                    wbbVar.r = 0.0f;
                    wbbVar.n = 0.0f;
                    if (wbbVar.e != null) {
                        try {
                            new File(wbbVar.e).delete();
                            wbbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    wbbVar.d();
                    ob8Var.e1(false);
                    break;
                }
                break;
            case 8:
                hib hibVar3 = ob8Var.D0;
                hibVar3.m();
                pl.f3(new wa8(hibVar3, (byte) 1), 30L);
                break;
            case 9:
                yd6 yd6Var = yd6.N;
                if (yd6Var != null) {
                    boolean z4 = !yd6Var.r();
                    yd6.N.D(z4);
                    ob8Var.U1.b(z4, true);
                    break;
                }
                break;
            case 10:
                ba8 ba8Var = ob8Var.F0;
                if (!ob8Var.x0(false)) {
                    c3b v = c3b.v(ob8Var.w2, false);
                    if (v.e && v.f.amount <= 0) {
                        ba8Var.j(ob8Var.x0(false));
                        break;
                    } else {
                        ba8Var.o();
                        break;
                    }
                } else {
                    ba8Var.j(ob8Var.x0(false));
                    break;
                }
                break;
            case 11:
                Context context = ob8Var.getContext();
                x73 x73Var = ob8Var.v0;
                ly0 ly0Var = new ly0(1, (stb) x73Var, context, false);
                ly0Var.H(wtb.v0(wtb.h5, x73Var));
                LinearLayout linearLayout = new LinearLayout(ob8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                bf0 bf0Var = new bf0(ob8Var.getContext());
                bf0Var.getImageReceiver().M(1);
                iw6.d0(ob8Var.w2).f2(bf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(bf0Var, sye.t(es7.f2, es7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(ob8Var.getContext());
                textView.setTypeface(pl.o());
                textView.setGravity(17);
                uub.X(textView, wtb.j5, x73Var);
                zt2.q(20.0f, 1, 2131744143, textView, null);
                linearLayout.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(ob8Var.getContext());
                textView2.setGravity(17);
                uub.X(textView2, wtb.r5, x73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(pl.U2(qf6.M0(2131744142, null)));
                linearLayout.addView(textView2, sye.t(-1, -2, 1, 32, 9, 32, 19));
                b61 b61Var = new b61(x73Var, ob8Var.getContext(), true);
                b61Var.i(qf6.M0(2131744146, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                no2 no2Var = new no2(R.drawable.mini_switch_lock, 0);
                no2Var.n = 1;
                spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
                b61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) qf6.M0(2131747485, null)), false);
                linearLayout.addView(b61Var, sye.r(-1, 48, 1));
                b61Var.setOnClickListener(new sz5(ob8Var, ly0Var, (byte) 17));
                ly0Var.N = linearLayout;
                ((yhb) ob8Var.K1).h(ly0Var);
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    break;
                }
                break;
            case 12:
                if (ob8Var.e3) {
                    z7b.y0();
                } else {
                    ((yhb) ob8Var.K1).h(new z7b(ob8Var.getContext(), ob8Var.W0.getY() + ob8Var.getY(), 0, ob8Var.v0));
                }
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                    break;
                }
                break;
            default:
                ob8Var.getClass();
                ((yhb) ob8Var.K1).h(new z7b(ob8Var.getContext(), ob8Var.W0.getY() + ob8Var.getY(), 0, ob8Var.v0));
                ib8 ib8Var3 = ob8Var.n1;
                if (ib8Var3 != null) {
                    ib8Var3.a();
                    break;
                }
                break;
        }
    }
}
