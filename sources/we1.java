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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class we1 extends e {
    public ve1 a;
    public ve1 b;
    public r7 c;
    public atb d;

    public final void Z() {
        String str;
        TLRPC.User f = dgc.h(this.currentAccount).f();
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
            TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(dgc.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            dgc.h(this.currentAccount).u(true);
            or7.f(this.currentAccount).k(or7.j0, new Object[0]);
            or7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new ag2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        atb atbVar = this.d;
        cub.l(this.actionBar, 3, etb.f8, atbVar);
        final byte b = 1;
        cub.l(this.actionBar, 1, etb.v8, atbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ue6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.x().h(1, R.drawable.ic_ab_done, gl.M(56.0f), ue6.M0(2131751311, null));
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(dgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = dgc.h(this.currentAccount).f();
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
        int i = etb.H6;
        cub.D(ve1Var2, i, atbVar);
        ve1 ve1Var3 = this.a;
        int i2 = etb.G6;
        cub.X(ve1Var3, i2, atbVar);
        this.a.setBackgroundDrawable(null);
        ve1 ve1Var4 = this.a;
        int i3 = etb.k6;
        int i4 = etb.l6;
        int i5 = etb.p7;
        cub.F(ve1Var4, i3, i4, i5, atbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(ue6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(ue6.M0(2131750646, null));
        cub.v(this.a, i2, atbVar);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, vxe.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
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
        cub.D(this.b, i, atbVar);
        cub.X(this.b, i2, atbVar);
        this.b.setBackgroundDrawable(null);
        cub.F(this.b, i3, i4, i5, atbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(ue6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(ue6.M0(2131748775, null));
        cub.v(this.b, i2, atbVar);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, vxe.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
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
    public final atb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ve1 ve1Var = this.a;
        int i = etb.k6;
        arrayList.add(new eub(ve1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        ve1 ve1Var2 = this.a;
        int i2 = etb.l6;
        arrayList.add(new eub(ve1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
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
