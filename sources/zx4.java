// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zx4 extends vtg implements ome, dg6, raa, ez4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final bz4 d;
    public final /* synthetic */ ay4 e;

    public zx4(ay4 ay4Var) {
        this.e = ay4Var;
        Handler handler = new Handler();
        this.a = ay4Var;
        this.b = ay4Var;
        this.c = handler;
        this.d = new bz4();
    }

    @Override // vtg
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // vtg
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // ome
    public final nme f() {
        return this.e.f();
    }

    @Override // raa
    public final nq g() {
        return (nq) this.e.e.d;
    }

    @Override // dg6
    public final fg6 m() {
        return this.e.O;
    }

    @Override // ez4
    public final void a() {
    }
}
