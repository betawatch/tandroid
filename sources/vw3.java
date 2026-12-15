// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vw3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public vw3(vwb vwbVar) {
        this.a = (byte) 1;
        this.c = vwbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        ki6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((vwb) this.c).k0 == null || ((String) this.b) == null || bn9.d0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((yw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                vwb vwbVar = (vwb) obj;
                wrb wrbVar = vwbVar.m0;
                if (vwbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (vwbVar.w() && vwbVar.a()) {
                            if (!vwbVar.B()) {
                                CharSequence q = vwbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            vwbVar.t();
                            vwbVar.e(true);
                            pbf pbfVar = vwbVar.D;
                            if (pbfVar != null) {
                                pbfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!vwbVar.I() && (r = vwbVar.r(vwbVar.W, false)) != null) {
                            vwbVar.u = 0;
                            vwbVar.v = r.length();
                            vwbVar.t();
                            vwbVar.v();
                            bm.r(wrbVar);
                            bm.f3(wrbVar);
                        }
                    } else if (itemId == 3) {
                        if (vwbVar.k0 != null) {
                            String language = ki6.D0().y.getLanguage();
                            wt wtVar = vwbVar.k0;
                            CharSequence q2 = vwbVar.q();
                            String str = (String) this.b;
                            wrb wrbVar2 = new wrb(this, (byte) 5);
                            o oVar = wtVar.a;
                            bec.M0(oVar.M, oVar.N, str, language, q2, null, wrbVar2);
                        }
                        vwbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (vwbVar.w()) {
                            qwb qwbVar = vwbVar.W;
                            db7 messageObject = qwbVar instanceof yd2 ? ((yd2) qwbVar).getMessageObject() : null;
                            if (messageObject != null && vwbVar.q() != null) {
                                vwbVar.H(vwbVar.u, vwbVar.v, messageObject);
                                vwbVar.e(true);
                            }
                        }
                        vwbVar.t();
                    } else if (itemId == 16908320) {
                        vwbVar.C();
                        vwbVar.t();
                    } else if (itemId == 16908322) {
                        vwbVar.G();
                        vwbVar.t();
                    } else {
                        vwbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((yw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, ki6.M0(2131746082, null));
                menu.add(0, 3, 2, ki6.M0(2131743514, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((yw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        vwb vwbVar;
        qwb qwbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((vwb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((vwb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (qwbVar = (vwbVar = (vwb) this.c).W) != null) {
                    CharSequence r = vwbVar.r(qwbVar, false);
                    if (!((vwb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((vwb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        vwb vwbVar2 = (vwb) this.c;
                        if (vwbVar2.Z || (vwbVar2.u <= 0 && vwbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((vwb) this.c) instanceof ar9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    vwb vwbVar3 = (vwb) this.c;
                    if (vwbVar3 instanceof ar9) {
                        try {
                            uwb uwbVar = vwbVar3.C;
                            context = uwbVar != null ? uwbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                vwb vwbVar4 = (vwb) this.c;
                if (vwbVar4.k0 == null || vwbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    e3f.b(((vwb) this.c).q().toString(), new hwb(this, menu), new hwb(this, menu), false);
                }
                return true;
        }
    }

    public vw3(yw3 yw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = yw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
