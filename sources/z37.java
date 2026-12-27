// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class z37 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ii0 n;
    public final /* synthetic */ Object r;

    public /* synthetic */ z37(q57 q57Var, int i, ArrayList arrayList, boolean z, long j, int i2, int i3, long j2) {
        this.n = q57Var;
        this.b = i;
        this.r = arrayList;
        this.h = z;
        this.c = j;
        this.e = i2;
        this.f = i3;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.r;
        ii0 ii0Var = this.n;
        switch (b) {
            case 0:
                q57 q57Var = (q57) ii0Var;
                ArrayList arrayList = (ArrayList) obj;
                int i3 = this.b;
                boolean z = this.h;
                long j = this.c;
                int i4 = this.e;
                int i5 = this.f;
                long j2 = this.d;
                if (i3 == 0) {
                    try {
                        if (arrayList.isEmpty() || z) {
                            q57Var.getMessagesStorage().H(i4, i5, j, j2);
                            j2 = j2;
                            i5 = i5;
                            i4 = i4;
                            j = j;
                            if (arrayList.isEmpty()) {
                            }
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                q57Var.getMessagesStorage().b.beginTransaction();
                int i6 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                SQLitePreparedStatement executeFast = i6 != 0 ? q57Var.getMessagesStorage().b.executeFast("REPLACE INTO media_topics VALUES(?, ?, ?, ?, ?, ?)") : q57Var.getMessagesStorage().b.executeFast("REPLACE INTO media_v4 VALUES(?, ?, ?, ?, ?)");
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    TLRPC.Message message = (TLRPC.Message) obj2;
                    if (q57.u(message)) {
                        executeFast.requery();
                        vh7.E5(message);
                        i = i6;
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer);
                        i2 = i3;
                        executeFast.bindInteger(1, message.id);
                        executeFast.bindLong(2, j);
                        int i8 = 3;
                        if (i != 0) {
                            executeFast.bindLong(3, j2);
                            i8 = 4;
                        }
                        executeFast.bindInteger(i8, message.date);
                        executeFast.bindInteger(i8 + 1, i5);
                        executeFast.bindByteBuffer(i8 + 2, nativeByteBuffer);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                    } else {
                        i = i6;
                        i2 = i3;
                    }
                    i6 = i;
                    i3 = i2;
                }
                int i9 = i3;
                executeFast.dispose();
                if (!z || i4 != 0 || i9 != 0) {
                    int i10 = (z && i9 == 0) ? 1 : ((TLRPC.Message) arrayList.get(arrayList.size() - 1)).id;
                    if (i9 != 0) {
                        q57Var.getMessagesStorage().v(j, i10, ((TLRPC.Message) arrayList.get(0)).id, i5, j2);
                    } else if (i4 != 0) {
                        q57Var.getMessagesStorage().v(j, i10, i4, i5, j2);
                    } else {
                        q57Var.getMessagesStorage().v(j, i10, ConnectionsManager.DEFAULT_DATACENTER_ID, i5, j2);
                    }
                }
                q57Var.getMessagesStorage().b.commitTransaction();
                break;
            default:
                ((at7) ii0Var).H0(this.b, this.e, this.f, this.c, this.d, (TLRPC.messages_Messages) obj, this.h);
                break;
        }
    }

    public /* synthetic */ z37(at7 at7Var, int i, TLRPC.messages_Messages messages_messages, long j, long j2, int i2, int i3, boolean z) {
        this.n = at7Var;
        this.b = i;
        this.r = messages_messages;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = i3;
        this.h = z;
    }
}
