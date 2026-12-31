// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z51 {
    public final Context a;
    public final int b;
    public final wue c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public jnb l;
    public int m;
    public boolean n;

    public z51(e eVar, Runnable runnable) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = eVar.getContext();
        this.b = eVar.getCurrentAccount();
        this.d = eVar;
        this.e = runnable;
        this.c = eVar.getResourceProvider();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
    
        if (r5 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c6, code lost:
    
        if (r5 != false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ArrayList arrayList, kgf kgfVar, boolean z) {
        String str;
        kgfVar.V();
        int d = d();
        str = "";
        if (!this.h) {
            String M0 = (d & 1) != 0 ? rf6.M0(2131750699, null) : "";
            if ((d & 2) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(rf6.M0(2131750650, null));
            }
            if ((d & 4) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(rf6.M0(2131750714, null));
            }
            if ((d & 8) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(rf6.M0(2131750641, null));
            }
            ArrayList arrayList2 = this.j;
            if (!arrayList2.isEmpty()) {
                if (TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(rf6.H(',', "Chats", arrayList2.size()));
                } else {
                    StringBuilder l = c50.l(M0, " + ");
                    l.append(arrayList2.size());
                    M0 = l.toString();
                }
            }
            if (TextUtils.isEmpty(M0)) {
                M0 = rf6.M0(2131752720, null);
            }
            aff f = aff.f(rf6.M0(2131752721, null), M0, 101);
            f.g = z;
            arrayList.add(f);
        }
        boolean z2 = this.i;
        boolean z3 = this.h;
        if (!z2) {
        }
        str = (d & 1) != 0 ? rf6.M0(2131750699, null) : "";
        if ((d & 2) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(rf6.M0(2131750650, null));
        }
        if ((d & 4) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(rf6.M0(2131750714, null));
        }
        if ((d & 8) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(rf6.M0(2131750641, null));
        }
        ArrayList arrayList3 = this.k;
        if (!arrayList3.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                str = str.concat(rf6.H(',', "Chats", arrayList3.size()));
            } else {
                StringBuilder l2 = c50.l(str, " + ");
                l2.append(arrayList3.size());
                str = l2.toString();
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = rf6.M0(2131752722, null);
        }
        aff f2 = aff.f(rf6.M0(2131752723, null), str, ws7.n1);
        f2.g = z;
        arrayList.add(f2);
        kgfVar.U();
    }

    public final xzb b() {
        xzb xzbVar = new xzb();
        int d = d();
        xzbVar.flags = d & (-49);
        xzbVar.existing_chats = (d & 1) != 0;
        xzbVar.new_chats = (d & 2) != 0;
        xzbVar.contacts = (d & 4) != 0;
        xzbVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        xzbVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            xzbVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                xzbVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            gg7 w12 = gg7.w1(zhf.w0);
            xzbVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                xzbVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return xzbVar;
    }

    public final jnb c() {
        jnb jnbVar = new jnb();
        int d = d();
        jnbVar.flags = d & (-49);
        jnbVar.existing_chats = (d & 1) != 0;
        jnbVar.new_chats = (d & 2) != 0;
        jnbVar.contacts = (d & 4) != 0;
        jnbVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        jnbVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            jnbVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                jnbVar.users.add((Long) arrayList2.get(i));
            }
        }
        if (!this.h) {
            gg7 w12 = gg7.w1(zhf.w0);
            jnbVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                jnbVar.users.add((Long) arrayList.get(i2));
            }
        }
        return jnbVar;
    }

    public final int d() {
        return this.h ? this.g : this.f;
    }

    public final b0c e() {
        b0c b0cVar = new b0c();
        int d = d();
        b0cVar.flags = d & (-49);
        b0cVar.existing_chats = (d & 1) != 0;
        b0cVar.new_chats = (d & 2) != 0;
        b0cVar.contacts = (d & 4) != 0;
        b0cVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        b0cVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            b0cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                b0cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return b0cVar;
    }

    public final pnb f() {
        pnb pnbVar = new pnb();
        int d = d();
        pnbVar.flags = d & (-49);
        pnbVar.existing_chats = (d & 1) != 0;
        pnbVar.new_chats = (d & 2) != 0;
        pnbVar.contacts = (d & 4) != 0;
        pnbVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        pnbVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            pnbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                pnbVar.users.add((Long) arrayList.get(i));
            }
        }
        return pnbVar;
    }

    public final boolean g() {
        jnb jnbVar = this.l;
        if (jnbVar == null || jnbVar.exclude_selected != this.h || (jnbVar.flags & (-49)) != d()) {
            return true;
        }
        boolean z = this.h;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (arrayList2.size() != this.l.users.size()) {
            return true;
        }
        for (int i = 0; i < arrayList2.size(); i++) {
            if (!this.l.users.contains(arrayList2.get(i))) {
                return true;
            }
        }
        if (this.i && !this.h) {
            if (arrayList.size() != this.l.exclude_users.size()) {
                return true;
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!this.l.exclude_users.contains(arrayList.get(i2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean h(aff affVar) {
        boolean z;
        int i = affVar.d;
        e eVar = this.d;
        byte b = 0;
        byte b2 = 1;
        if (i == 101) {
            z = true;
        } else {
            if (i != 103) {
                Runnable runnable = this.e;
                if (i == 102) {
                    runnable.run();
                    return true;
                }
                if (i == 104) {
                    runnable.run();
                    return true;
                }
                if (affVar.a != 11) {
                    return false;
                }
                boolean z2 = affVar.x;
                String E1 = gg7.w1(this.b).E1(affVar.y, false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                String M0 = rf6.M0(!z2 ? 2131752629 : 2131752627, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.a0(null, null, !z2 ? 2131752630 : 2131752628, E1);
                alertDialog$Builder.j(rf6.M0(2131745852, null), new li(this, z2, affVar, b2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                if (eVar != null) {
                    eVar.showDialog(bfVar);
                    return true;
                }
                bfVar.show();
                return true;
            }
            z = false;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(d(), z ? this.j : this.k, z);
        usersSelectActivity.y = (byte) 2;
        usersSelectActivity.K = false;
        boolean z3 = this.i;
        usersSelectActivity.J = (!z3 || this.h || z) ? false : true;
        usersSelectActivity.K = false;
        usersSelectActivity.L = z3;
        usersSelectActivity.M = !z && this.n;
        usersSelectActivity.n = new y51(this, z, b);
        if (eVar != null) {
            eVar.presentFragment(usersSelectActivity);
            return true;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return true;
        }
        uh0 uh0Var = new uh0();
        uh0Var.a = true;
        T.showAsSheet(usersSelectActivity, uh0Var);
        return true;
    }

    public final void i(jnb jnbVar) {
        this.i = true;
        this.l = jnbVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (jnbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = jnbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = jnbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = jnbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(pnb pnbVar) {
        jnb jnbVar;
        this.i = false;
        if (pnbVar != null) {
            jnbVar = new jnb();
            this.l = jnbVar;
            jnbVar.flags = pnbVar.flags;
            jnbVar.existing_chats = pnbVar.existing_chats;
            jnbVar.new_chats = pnbVar.new_chats;
            jnbVar.contacts = pnbVar.contacts;
            jnbVar.non_contacts = pnbVar.non_contacts;
            jnbVar.exclude_selected = pnbVar.exclude_selected;
            jnbVar.users = pnbVar.users;
        } else {
            jnbVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (jnbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = jnbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = jnbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = jnbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(pgf pgfVar) {
        if (this.h || !this.j.isEmpty() || this.f != 0) {
            return true;
        }
        dy0.H.a();
        View K1 = pgfVar.K1(101);
        int i = -this.m;
        this.m = i;
        pm.F3(i, K1, null);
        pgfVar.E0(pgfVar.J1(101));
        return false;
    }

    public z51(Activity activity, int i, p92 p92Var, wue wueVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = p92Var;
        this.c = wueVar;
    }
}
