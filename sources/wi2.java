// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wi2 extends q4f {
    public final f6f e;
    public final long f;
    public final d6f h;
    public String n;
    public tta r;
    public boolean s = false;

    public wi2(f6f f6fVar, long j, d6f d6fVar) {
        this.e = f6fVar;
        this.f = j;
        this.h = d6fVar;
        vi2 vi2Var = new vi2(this, (byte) 0);
        if (f6fVar.b) {
            vi2Var.run();
        } else {
            f6fVar.e.add(vi2Var);
        }
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        sta E = this.simpleActionBar.E();
        getResourceProvider();
        tta a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new s30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.r.setContentDescription(ki6.M0(2131745398, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            d3f c = d3f.c(1, R.drawable.msg_archive_hide, ki6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(d3f.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(d3f.v(ki6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            tub tubVar = (tub) obj;
            if (tubVar != null && !pe2.n0(tubVar)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = nm.N3(lowerCase);
                    String lowerCase2 = tubVar.title.toLowerCase();
                    String N32 = nm.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !g59.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = tubVar.id;
                d3f d3fVar = new d3f(11);
                d3fVar.x = true;
                d3fVar.y = -j2;
                d3fVar.N(j == j2);
                arrayList.add(d3fVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            d3f c2 = d3f.c(2, R.drawable.msg_channel_create, ki6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(d3f.E(null));
        tta ttaVar = this.r;
        if (ttaVar != null) {
            ttaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(2131751154, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        d6f d6fVar = this.h;
        if (i == 1) {
            d6fVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (d3fVar.a == 12) {
                finishFragment();
                d6fVar.a(getMessagesController().O0(Long.valueOf(-d3fVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences g1 = gj7.g1();
        boolean z = y21.a;
        presentFragment(new v8(0));
        g1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            f6f f6fVar = this.e;
            f6fVar.b = false;
            f6fVar.e.add(new vi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
