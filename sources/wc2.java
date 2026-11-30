// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wc2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final uc2 f;
    public final int g;
    public m8 h;
    public final vc2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public wc2(Context context, int i, hl8 hl8Var, boolean z, final vc2 vc2Var, kqb kqbVar) {
        final byte b = 1;
        this.g = i;
        this.i = vc2Var;
        final byte b2 = 0;
        uc2 uc2Var = new uc2(z ? R.drawable.popup_fixed_alert : 0, 0, kqbVar, context);
        uc2Var.U = new Path();
        this.f = uc2Var;
        uc2Var.setFitItems(true);
        if (hl8Var != null) {
            a8 c = r7.c(false, false, uc2Var, R.drawable.msg_arrow_back, sc6.M0(2131753741, null), false, kqbVar);
            this.a = c;
            c.setOnClickListener(new x60(hl8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, uc2Var, R.drawable.msg_tone_on, sc6.M0(2131744995, null), false, kqbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ wc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vc2 vc2Var2 = vc2Var;
                wc2 wc2Var = this.b;
                switch (b3) {
                    case 0:
                        wc2Var.a();
                        vc2Var2.n();
                        break;
                    case 1:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.l);
                        break;
                    case 2:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.k);
                        break;
                    case 3:
                        wc2Var.a();
                        vc2Var2.m();
                        break;
                    case 4:
                        wc2Var.a();
                        gl.d3(new io1(vc2Var2, (byte) 28));
                        break;
                    default:
                        vc2Var2.i();
                        wc2Var.a();
                        break;
                }
            }
        });
        a8 c3 = r7.c(false, false, uc2Var, R.drawable.msg_mute_1h, sc6.M0(2131748057, null), false, kqbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ wc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vc2 vc2Var2 = vc2Var;
                wc2 wc2Var = this.b;
                switch (b3) {
                    case 0:
                        wc2Var.a();
                        vc2Var2.n();
                        break;
                    case 1:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.l);
                        break;
                    case 2:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.k);
                        break;
                    case 3:
                        wc2Var.a();
                        vc2Var2.m();
                        break;
                    case 4:
                        wc2Var.a();
                        gl.d3(new io1(vc2Var2, (byte) 28));
                        break;
                    default:
                        vc2Var2.i();
                        wc2Var.a();
                        break;
                }
            }
        });
        a8 c4 = r7.c(false, false, uc2Var, R.drawable.msg_mute_1h, sc6.M0(2131748057, null), false, kqbVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ wc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                vc2 vc2Var2 = vc2Var;
                wc2 wc2Var = this.b;
                switch (b32) {
                    case 0:
                        wc2Var.a();
                        vc2Var2.n();
                        break;
                    case 1:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.l);
                        break;
                    case 2:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.k);
                        break;
                    case 3:
                        wc2Var.a();
                        vc2Var2.m();
                        break;
                    case 4:
                        wc2Var.a();
                        gl.d3(new io1(vc2Var2, (byte) 28));
                        break;
                    default:
                        vc2Var2.i();
                        wc2Var.a();
                        break;
                }
            }
        });
        r7.c(false, false, uc2Var, R.drawable.msg_mute_period, sc6.M0(2131748054, null), false, kqbVar).setOnClickListener(new tc2(this, context, kqbVar, i, vc2Var, (byte) 0));
        final byte b4 = 3;
        r7.c(false, false, uc2Var, R.drawable.msg_customize, sc6.M0(2131747636, null), false, kqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ wc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                vc2 vc2Var2 = vc2Var;
                wc2 wc2Var = this.b;
                switch (b32) {
                    case 0:
                        wc2Var.a();
                        vc2Var2.n();
                        break;
                    case 1:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.l);
                        break;
                    case 2:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.k);
                        break;
                    case 3:
                        wc2Var.a();
                        vc2Var2.m();
                        break;
                    case 4:
                        wc2Var.a();
                        gl.d3(new io1(vc2Var2, (byte) 28));
                        break;
                    default:
                        vc2Var2.i();
                        wc2Var.a();
                        break;
                }
            }
        });
        a8 c5 = r7.c(false, false, uc2Var, 0, "", false, kqbVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ wc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                vc2 vc2Var2 = vc2Var;
                wc2 wc2Var = this.b;
                switch (b32) {
                    case 0:
                        wc2Var.a();
                        vc2Var2.n();
                        break;
                    case 1:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.l);
                        break;
                    case 2:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.k);
                        break;
                    case 3:
                        wc2Var.a();
                        vc2Var2.m();
                        break;
                    case 4:
                        wc2Var.a();
                        gl.d3(new io1(vc2Var2, (byte) 28));
                        break;
                    default:
                        vc2Var2.i();
                        wc2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        nrb.h(pqb.H8, kqbVar, frameLayout);
        uc2Var.a(frameLayout, que.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setTextSize(1, 13.0f);
        nrb.X(textView, pqb.E8, kqbVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        uc2Var.a(textView, que.o(-2, -2));
        int i2 = pqb.I5;
        hf0 Y = pqb.Y(pqb.v0(i2, kqbVar), 0, 6);
        jrb M = nrb.M(i2);
        textView.setBackground(Y);
        nrb.j(textView, Y, null, M, kqbVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: sc2
            public final /* synthetic */ wc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                vc2 vc2Var2 = vc2Var;
                wc2 wc2Var = this.b;
                switch (b32) {
                    case 0:
                        wc2Var.a();
                        vc2Var2.n();
                        break;
                    case 1:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.l);
                        break;
                    case 2:
                        wc2Var.a();
                        vc2Var2.p(wc2Var.k);
                        break;
                    case 3:
                        wc2Var.a();
                        vc2Var2.m();
                        break;
                    case 4:
                        wc2Var.a();
                        gl.d3(new io1(vc2Var2, (byte) 28));
                        break;
                    default:
                        vc2Var2.i();
                        wc2Var.a();
                        break;
                }
            }
        });
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = (i3 - (i4 * 3600)) / 60;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(sc6.M0(2131745412, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(sc6.M0(2131745411, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(sc6.M0(2131745410, null));
        }
        return sc6.a0("MuteForButton", null, 2131748055, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int w0 = pqb.w0(null, i, false);
        a8Var.c(i, i);
        a8Var.h(0.1f, i);
        if (a8Var.getTextView() == null || a8Var.getTextView().getCurrentTextColor() != w0) {
            a8Var.d(w0, w0);
            a8Var.setSelectorColor(pqb.p1(0.1f, w0));
        }
    }

    public final void a() {
        m8 m8Var = this.h;
        if (m8Var != null) {
            m8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            uc2 uc2Var = this.f;
            m8 m8Var = new m8(uc2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            uc2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
            this.h.setInputMethodMode(2);
            this.h.getContentView().setFocusableInTouchMode(true);
            while (view != eVar.getFragmentView()) {
                if (view.getParent() == null) {
                    return;
                }
                f += view.getX();
                f2 += view.getY();
                view = (View) view.getParent();
            }
            if (z) {
                measuredWidth = f - gl.O(8.0f);
                measuredHeight = gl.O(16.0f);
            } else {
                measuredWidth = f - (uc2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = uc2Var.getMeasuredHeight() / 2.0f;
            }
            this.h.showAtLocation(eVar.getFragmentView(), 0, (int) measuredWidth, (int) (f2 - measuredHeight));
            this.h.b();
        }
    }

    public final void e(long j, long j2, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.j < 200) {
            gl.d3(new n30((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = ce7.s1(i4).p2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (p2) {
            a8Var.j(sc6.M0(2131743495, null), R.drawable.msg_unmute, null);
            i = pqb.x6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.j(sc6.M0(2131748052, null), R.drawable.msg_mute, null);
            int i5 = pqb.q7;
            a8Var2.setVisibility(0);
            if (ce7.s1(i4).q2(j, j2)) {
                a8Var2.j(sc6.M0(2131744997, null), R.drawable.msg_tone_off, null);
            } else {
                a8Var2.j(sc6.M0(2131744995, null), R.drawable.msg_tone_on, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (p2 || this.o) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences sharedPreferences = ce7.s1(i4).X3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        a8 a8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            a8Var3.setVisibility(0);
            a8Var3.getImageView().setImageDrawable(hvb.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(hvb.a(i2));
            a8Var4.setText(b(i2));
        } else {
            a8Var4.setVisibility(8);
        }
        c(a8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet == null || hashSet.isEmpty()) {
            frameLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(gl.O2(sc6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), pqb.n6, 1, null, null));
        }
    }
}
