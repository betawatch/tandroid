// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zsd extends jsd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zsd(vj6 vj6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = vj6Var;
    }

    @Override // etd
    public final void a(Status status) {
        this.b.trySetException(new cp(status));
    }

    @Override // etd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // etd
    public final /* bridge */ /* synthetic */ void c(iga igaVar, boolean z) {
        byte b = this.c;
    }

    @Override // etd
    public final void d(bsd bsdVar) {
        try {
            k(bsdVar);
        } catch (DeadObjectException e) {
            a(etd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(etd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // jsd
    public final lf4[] f(bsd bsdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nsd) obj).a.b;
            default:
                nsd nsdVar = (nsd) bsdVar.f.get((vj6) obj);
                if (nsdVar == null) {
                    return null;
                }
                return nsdVar.a.b;
        }
    }

    @Override // jsd
    public final boolean g(bsd bsdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nsd) obj).a.c;
            default:
                nsd nsdVar = (nsd) bsdVar.f.get((vj6) obj);
                return nsdVar != null && nsdVar.a.c;
        }
    }

    @Override // jsd
    public final int h(bsd bsdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nsd) obj).a.d;
            default:
                nsd nsdVar = (nsd) bsdVar.f.get((vj6) obj);
                if (nsdVar != null) {
                    return nsdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(bsd bsdVar) {
        switch (this.c) {
            case 0:
                nsd nsdVar = (nsd) this.d;
                osd osdVar = nsdVar.a;
                osdVar.e.a.accept(bsdVar.b, this.b);
                vj6 vj6Var = osdVar.a.b;
                if (vj6Var != null) {
                    bsdVar.f.put(vj6Var, nsdVar);
                    break;
                }
                break;
            default:
                nsd nsdVar2 = (nsd) bsdVar.f.remove((vj6) this.d);
                if (nsdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((ep9) nsdVar2.b.c).b.accept(bsdVar.b, this.b);
                    nsdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public zsd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zsd(nsd nsdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = nsdVar;
    }

    private final /* bridge */ /* synthetic */ void i(iga igaVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(iga igaVar, boolean z) {
    }
}
