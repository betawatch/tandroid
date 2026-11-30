// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vga extends k99 {
    public final Context c;
    public boolean d;
    public boolean e;
    public ArrayList f;
    public final /* synthetic */ xga h;

    public vga(xga xgaVar, Context context) {
        this.h = xgaVar;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f != 1;
    }

    public final TLRPC.TL_forumTopic E(int i) {
        int i2 = i - 1;
        if (this.d) {
            i2 = i - 2;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_forumTopic) this.f.get(i2);
    }

    @Override // r99
    public final int b() {
        ArrayList arrayList = this.f;
        return (arrayList != null ? arrayList.size() + 1 : 0) + (this.d ? 1 : 0);
    }

    @Override // r99
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        long j;
        if (na9Var.f == 0) {
            gha ghaVar = (gha) na9Var.a;
            if (i == 1 && this.d) {
                ghaVar.setAsNewBotForumTopic(this.e);
                return;
            }
            if (this.f != null) {
                TLRPC.TL_forumTopic E = E(i);
                xga xgaVar = this.h;
                TLRPC.Dialog dialog = xgaVar.x2;
                boolean z = E != null && xgaVar.P1.h((long) E.id) >= 0;
                yga ygaVar = ghaVar.b;
                int i2 = ghaVar.f;
                de0 de0Var = ghaVar.a;
                TextView textView = ghaVar.c;
                if (dialog != null) {
                    TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-dialog.id));
                    if (dialog.id > 0) {
                        textView.setText(E.title);
                        j = 0;
                    } else if (M0 == null) {
                        j = 0;
                        textView.setText("");
                    } else if (M0.monoforum) {
                        j = 0;
                        textView.setText(ce7.s1(i2).A1(fg3.n(E.from_id), false));
                    } else {
                        j = 0;
                        textView.setText(E.title);
                    }
                    if (fd2.p0(M0)) {
                        de0Var.setAnimatedEmojiDrawable(null);
                        de0Var.setImageDrawable(null);
                        long n = fg3.n(E.from_id);
                        if (fg3.D(n)) {
                            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(n));
                            nrb.X(textView, pqb.j5, ghaVar.h);
                            ygaVar.q(X1);
                            if (X1 != null) {
                                textView.setText(uv2.m(0, X1.first_name, X1.last_name));
                            } else {
                                textView.setText("");
                            }
                            de0Var.g(X1, ygaVar);
                            de0Var.setRoundRadius(gl.M(28.0f));
                        } else {
                            TLRPC.Chat M02 = ce7.s1(i2).M0(Long.valueOf(n));
                            if (M02 != null) {
                                textView.setText(M02.title);
                            } else {
                                textView.setText("");
                            }
                            ygaVar.p(M02);
                            de0Var.g(M0, ygaVar);
                        }
                    } else if (E.icon_emoji_id != j) {
                        de0Var.setImageDrawable(null);
                        de0Var.setAnimatedEmojiDrawable(new vl(13, pdc.t0, E.icon_emoji_id));
                    } else {
                        de0Var.setAnimatedEmojiDrawable(null);
                        mp4 mp4Var = new mp4(E.icon_color);
                        u36 u36Var = new u36(1, null);
                        String upperCase = E.title.trim().toUpperCase();
                        u36Var.a(upperCase.length() >= 1 ? upperCase.substring(0, 1) : "");
                        u36Var.i = 1.8f;
                        in2 in2Var = new in2(mp4Var, u36Var, 0, 0);
                        in2Var.x = true;
                        de0Var.setImageDrawable(in2Var);
                    }
                    de0Var.setRoundRadius((M0 == null || !M0.forum || z) ? gl.M(28.0f) : gl.M(16.0f));
                    ghaVar.d = dialog.id;
                    ghaVar.e = E.id;
                }
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0 || i == 2) {
            gha ghaVar = new gha(context, this.h.J0);
            ghaVar.setLayoutParams(new z99(-1, gl.M(100.0f)));
            view = ghaVar;
        } else {
            view = new View(context);
            view.setLayoutParams(new z99(-1, a.getCurrentActionBarHeight()));
        }
        return new v89(view);
    }
}
