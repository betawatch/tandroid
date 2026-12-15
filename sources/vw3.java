// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vw3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public vw3(twb twbVar) {
        this.a = (byte) 1;
        this.c = twbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        ii6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((twb) this.c).k0 == null || ((String) this.b) == null || zm9.d0().contains((String) this.b)) ? false : true);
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
                twb twbVar = (twb) obj;
                fub fubVar = twbVar.m0;
                if (twbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (twbVar.w() && twbVar.a()) {
                            if (!twbVar.B()) {
                                CharSequence q = twbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            twbVar.t();
                            twbVar.e(true);
                            nbf nbfVar = twbVar.D;
                            if (nbfVar != null) {
                                nbfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!twbVar.I() && (r = twbVar.r(twbVar.W, false)) != null) {
                            twbVar.u = 0;
                            twbVar.v = r.length();
                            twbVar.t();
                            twbVar.v();
                            bm.r(fubVar);
                            bm.f3(fubVar);
                        }
                    } else if (itemId == 3) {
                        if (twbVar.k0 != null) {
                            String language = ii6.D0().y.getLanguage();
                            wt wtVar = twbVar.k0;
                            CharSequence q2 = twbVar.q();
                            String str = (String) this.b;
                            fub fubVar2 = new fub(this, (byte) 4);
                            o oVar = wtVar.a;
                            zdc.M0(oVar.M, oVar.N, str, language, q2, null, fubVar2);
                        }
                        twbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (twbVar.w()) {
                            owb owbVar = twbVar.W;
                            bb7 messageObject = owbVar instanceof yd2 ? ((yd2) owbVar).getMessageObject() : null;
                            if (messageObject != null && twbVar.q() != null) {
                                twbVar.H(twbVar.u, twbVar.v, messageObject);
                                twbVar.e(true);
                            }
                        }
                        twbVar.t();
                    } else if (itemId == 16908320) {
                        twbVar.C();
                        twbVar.t();
                    } else if (itemId == 16908322) {
                        twbVar.G();
                        twbVar.t();
                    } else {
                        twbVar.e(false);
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
                menu.add(0, R.id.menu_quote, 1, ii6.M0(2131746082, null));
                menu.add(0, 3, 2, ii6.M0(2131743514, null));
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
        twb twbVar;
        owb owbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((twb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((twb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (owbVar = (twbVar = (twb) this.c).W) != null) {
                    CharSequence r = twbVar.r(owbVar, false);
                    if (!((twb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((twb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        twb twbVar2 = (twb) this.c;
                        if (twbVar2.Z || (twbVar2.u <= 0 && twbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((twb) this.c) instanceof yq9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    twb twbVar3 = (twb) this.c;
                    if (twbVar3 instanceof yq9) {
                        try {
                            swb swbVar = twbVar3.C;
                            context = swbVar != null ? swbVar.getContext() : a.b;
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
                twb twbVar4 = (twb) this.c;
                if (twbVar4.k0 == null || twbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    c3f.b(((twb) this.c).q().toString(), new fwb(this, menu), new fwb(this, menu), false);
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
