// default package

import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class wj extends EditTextBoldCursor implements kvb {
    public boolean N1;
    public int O1;
    public nvb P1;
    public int Q1;

    public final void B(int i, nvb nvbVar) {
        this.N1 = true;
        this.O1 = i;
        this.P1 = nvbVar;
        int w0 = svb.w0(i, nvbVar);
        this.Q1 = w0;
        setCursorColor(w0);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        if (this.N1) {
            hashSet.add(Integer.valueOf(this.O1));
        }
    }

    @Override // kvb
    public final void updateColors() {
        int w0;
        try {
            if (!this.N1 || (w0 = svb.w0(this.O1, this.P1)) == this.Q1) {
                return;
            }
            this.Q1 = w0;
            setCursorColor(w0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
