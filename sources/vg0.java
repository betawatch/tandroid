// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vg0 implements l93 {
    private r93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<nac> listeners = new ArrayList<>(1);

    public vg0(boolean z) {
        this.isNetwork = z;
    }

    @Override // l93
    public final void addTransferListener(nac nacVar) {
        nacVar.getClass();
        if (this.listeners.contains(nacVar)) {
            return;
        }
        this.listeners.add(nacVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        r93 r93Var = this.dataSpec;
        String str = dkc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            nac nacVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            pc3 pc3Var = (pc3) nacVar;
            synchronized (pc3Var) {
                if (z) {
                    if (r93Var != null) {
                    }
                    pc3Var.i += i;
                }
            }
        }
    }

    @Override // l93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        r93 r93Var = this.dataSpec;
        String str = dkc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((pc3) this.listeners.get(i)).g(r93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(r93 r93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(r93 r93Var) {
        this.dataSpec = r93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((pc3) this.listeners.get(i)).h(r93Var, this.isNetwork);
        }
    }
}
