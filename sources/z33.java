// default package

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z33 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z33(zcb zcbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = zcbVar;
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
                zcb zcbVar = (zcb) this.b;
                if (!zcbVar.b || (cursor = zcbVar.c) == null || cursor.isClosed()) {
                    return;
                }
                zcbVar.a = zcbVar.c.requery();
                return;
            case 1:
                pm.h3(new sh4(this, (byte) 18));
                return;
            default:
                ejg ejgVar = (ejg) this.b;
                synchronized (ejgVar.d) {
                    ejgVar.e = null;
                }
                ((ejg) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z33(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
