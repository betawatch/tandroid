// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zhd extends jhd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zhd(me6 me6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = me6Var;
    }

    @Override // eid
    public final void a(Status status) {
        this.b.trySetException(new bp(status));
    }

    @Override // eid
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // eid
    public final /* bridge */ /* synthetic */ void c(bza bzaVar, boolean z) {
        byte b = this.c;
    }

    @Override // eid
    public final void d(bhd bhdVar) {
        try {
            k(bhdVar);
        } catch (DeadObjectException e) {
            a(eid.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(eid.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // jhd
    public final vb4[] f(bhd bhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nhd) obj).a.b;
            default:
                nhd nhdVar = (nhd) bhdVar.f.get((me6) obj);
                if (nhdVar == null) {
                    return null;
                }
                return nhdVar.a.b;
        }
    }

    @Override // jhd
    public final boolean g(bhd bhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nhd) obj).a.c;
            default:
                nhd nhdVar = (nhd) bhdVar.f.get((me6) obj);
                return nhdVar != null && nhdVar.a.c;
        }
    }

    @Override // jhd
    public final int h(bhd bhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nhd) obj).a.d;
            default:
                nhd nhdVar = (nhd) bhdVar.f.get((me6) obj);
                if (nhdVar != null) {
                    return nhdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(bhd bhdVar) {
        switch (this.c) {
            case 0:
                nhd nhdVar = (nhd) this.d;
                ohd ohdVar = nhdVar.a;
                ohdVar.e.a.accept(bhdVar.b, this.b);
                me6 me6Var = ohdVar.a.b;
                if (me6Var != null) {
                    bhdVar.f.put(me6Var, nhdVar);
                    break;
                }
                break;
            default:
                nhd nhdVar2 = (nhd) bhdVar.f.remove((me6) this.d);
                if (nhdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((ci9) nhdVar2.b.c).b.accept(bhdVar.b, this.b);
                    nhdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public zhd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zhd(nhd nhdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = nhdVar;
    }

    private final /* bridge */ /* synthetic */ void i(bza bzaVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(bza bzaVar, boolean z) {
    }
}
