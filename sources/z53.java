// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class z53 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z53(ikb ikbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = ikbVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                ikb ikbVar = (ikb) this.b;
                if (!ikbVar.b || (cursor = ikbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                ikbVar.a = ikbVar.c.requery();
                return;
            case 1:
                gl.d3(new ql4(this, (byte) 12));
                return;
            default:
                agd agdVar = (agd) this.b;
                synchronized (agdVar.d) {
                    agdVar.e = null;
                }
                ((agd) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
