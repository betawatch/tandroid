// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class we1 extends e {
    public ve1 a;
    public ve1 b;
    public r7 c;
    public ysb d;

    public final void Y() {
        String str;
        TLRPC.User f = bgc.h(this.currentAccount).f();
        if (f == null || this.b.getText() == null || this.a.getText() == null) {
            return;
        }
        String obj = this.a.getText().toString();
        String obj2 = this.b.getText().toString();
        String str2 = f.first_name;
        if (str2 == null || !str2.equals(obj) || (str = f.last_name) == null || !str.equals(obj2)) {
            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
            updateprofile.flags = 3;
            updateprofile.first_name = obj;
            f.first_name = obj;
            updateprofile.last_name = obj2;
            f.last_name = obj2;
            TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(bgc.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            bgc.h(this.currentAccount).u(true);
            nr7.f(this.currentAccount).k(nr7.j0, new Object[0]);
            nr7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new ag2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ysb ysbVar = this.d;
        aub.l(this.actionBar, 3, ctb.f8, ysbVar);
        final byte b = 1;
        aub.l(this.actionBar, 1, ctb.v8, ysbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ve6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.x().h(1, R.drawable.ic_ab_done, gl.M(56.0f), ve6.M0(2131751311, null));
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(bgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = bgc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        final byte b2 = 0;
        ve1 ve1Var = new ve1(this, context, (byte) 0);
        this.a = ve1Var;
        ve1Var.setTextSize(1, 18.0f);
        ve1 ve1Var2 = this.a;
        int i = ctb.H6;
        aub.D(ve1Var2, i, ysbVar);
        ve1 ve1Var3 = this.a;
        int i2 = ctb.G6;
        aub.X(ve1Var3, i2, ysbVar);
        this.a.setBackgroundDrawable(null);
        ve1 ve1Var4 = this.a;
        int i3 = ctb.k6;
        int i4 = ctb.l6;
        int i5 = ctb.p7;
        aub.F(ve1Var4, i3, i4, i5, ysbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(ve6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(ve6.M0(2131750646, null));
        aub.v(this.a, i2, ysbVar);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, uxe.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ue1
            public final /* synthetic */ we1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                we1 we1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            we1Var.b.requestFocus();
                            ve1 ve1Var5 = we1Var.b;
                            ve1Var5.setSelection(ve1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            we1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        ve1 ve1Var5 = new ve1(this, context, (byte) 1);
        this.b = ve1Var5;
        ve1Var5.setTextSize(1, 18.0f);
        aub.D(this.b, i, ysbVar);
        aub.X(this.b, i2, ysbVar);
        this.b.setBackgroundDrawable(null);
        aub.F(this.b, i3, i4, i5, ysbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(ve6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(ve6.M0(2131748778, null));
        aub.v(this.b, i2, ysbVar);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, uxe.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ue1
            public final /* synthetic */ we1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                we1 we1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            we1Var.b.requestFocus();
                            ve1 ve1Var52 = we1Var.b;
                            ve1Var52.setSelection(ve1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            we1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            ve1 ve1Var6 = this.a;
            ve1Var6.setSelection(ve1Var6.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ve1 ve1Var = this.a;
        int i = ctb.k6;
        arrayList.add(new cub(ve1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        ve1 ve1Var2 = this.a;
        int i2 = ctb.l6;
        arrayList.add(new cub(ve1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (fg7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        gl.F3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            gl.e3(new gs0(this, (byte) 24), 100L);
        }
    }
}
