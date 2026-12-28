// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class v71 extends e {
    public va3 a;
    public kf9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public v71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 14));
        this.simpleActionBar.setTitle(ki6.M0(2131747477, null));
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.b;
        va3 va3Var = new va3(this, (byte) 2);
        this.a = va3Var;
        kf9Var2.setAdapter(va3Var);
        this.b.setOnItemClickListener(new ag0(this, (byte) 22));
        frameLayout.addView(this.b);
        h0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0() {
        ArrayList arrayList;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.c;
        if (z || this.a == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        arrayList2.add(new u71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new u71(2, (n71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new u71(3, null));
            arrayList2.add(new u71(4, null));
        }
        arrayList2.add(new u71(3, null));
        va3 va3Var = this.a;
        if (va3Var != null) {
            if (arrayList != null) {
                va3Var.E(arrayList, arrayList2);
            } else {
                va3Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        h0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
