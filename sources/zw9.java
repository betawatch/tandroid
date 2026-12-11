// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zw9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public ye9 b;
    public xe9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String a0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        }
        if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        }
        return (i / 1000) + " kbps";
    }

    public final void b0(int i, CharSequence[] charSequenceArr, yw9 yw9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(i, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new hi((Object) this, (Object) yw9Var, (byte) 10));
        showDialog(ceVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 4;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(jh6.M0(2131745640, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                ye9 ye9Var = new ye9(context, null);
                this.b = ye9Var;
                ye9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new pa6());
                this.b.setVerticalScrollBarEnabled(false);
                ye9 ye9Var2 = this.b;
                z30 z30Var = new z30(context, b3);
                this.c = z30Var;
                ye9Var2.setAdapter(z30Var);
                this.b.setOnItemClickListener(new cb9(this, b));
                frameLayout.addView(this.b, b1f.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(jh6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, b));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                ye9 ye9Var3 = new ye9(context, null);
                this.b = ye9Var3;
                ye9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new pa6());
                this.b.setVerticalScrollBarEnabled(false);
                ye9 ye9Var4 = this.b;
                z30 z30Var2 = new z30(context, b2);
                this.c = z30Var2;
                ye9Var4.setAdapter(z30Var2);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, b1f.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.a;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        byte b = this.a;
        return true;
    }
}
